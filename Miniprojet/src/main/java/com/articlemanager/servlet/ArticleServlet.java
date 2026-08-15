package com.articlemanager.servlet;

import com.articlemanager.dao.ArticleDAO;
import com.articlemanager.model.Article;
import com.articlemanager.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import java.io.IOException;
import java.math.BigDecimal;
import java.sql.Date;
import java.util.List;

@WebServlet(urlPatterns = {"/articles", "/article/add", "/article/edit", "/article/delete"})
public class ArticleServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ArticleDAO articleDAO;
    
    @Override
    public void init() {
        articleDAO = new ArticleDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        
        if ("/articles".equals(path)) {
            // List all articles
            List<Article> articles = articleDAO.findAll();
            request.setAttribute("articles", articles);
            request.getRequestDispatcher("/article-list.jsp").forward(request, response);
        } else if ("/article/add".equals(path)) {
            // Show add article form
            request.getRequestDispatcher("/article-form.jsp").forward(request, response);
        } else if ("/article/edit".equals(path)) {
            // Show edit article form
            String idStr = request.getParameter("id");
            if (idStr != null && !idStr.trim().isEmpty()) {
                try {
                    int id = Integer.parseInt(idStr);
                    Article article = articleDAO.findById(id);
                    if (article != null) {
                        request.setAttribute("article", article);
                        request.getRequestDispatcher("/article-form.jsp").forward(request, response);
                        return;
                    }
                } catch (NumberFormatException e) {
                    // Invalid ID format, continue to redirect
                }
            }
            response.sendRedirect(request.getContextPath() + "/articles");
        } else if ("/article/delete".equals(path)) {
            // Delete article
            String idStr = request.getParameter("id");
            if (idStr != null && !idStr.trim().isEmpty()) {
                try {
                    int id = Integer.parseInt(idStr);
                    if (articleDAO.delete(id)) {
                        request.getSession().setAttribute("message", "Article deleted successfully");
                    } else {
                        request.getSession().setAttribute("errorMessage", "Failed to delete article");
                    }
                } catch (NumberFormatException e) {
                    request.getSession().setAttribute("errorMessage", "Invalid article ID");
                }
            }
            response.sendRedirect(request.getContextPath() + "/articles");
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String path = request.getServletPath();
        
        if ("/article/add".equals(path) || "/article/edit".equals(path)) {
            String description = request.getParameter("description");
            String priceStr = request.getParameter("price");
            String expiryDateStr = request.getParameter("expiryDate");
            String stockQuantityStr = request.getParameter("stockQuantity");
            String idStr = request.getParameter("id"); // Only used for edit
            
            // Validate input
            if (description == null || description.trim().isEmpty() ||
                priceStr == null || priceStr.trim().isEmpty() ||
                stockQuantityStr == null || stockQuantityStr.trim().isEmpty()) {
                
                request.setAttribute("errorMessage", "Description, price, and stock quantity are required");
                request.getRequestDispatcher("/article-form.jsp").forward(request, response);
                return;
            }
            
            try {
                BigDecimal price = new BigDecimal(priceStr);
                Date expiryDate = null;
                if (expiryDateStr != null && !expiryDateStr.trim().isEmpty()) {
                    expiryDate = Date.valueOf(expiryDateStr);
                }
                int stockQuantity = Integer.parseInt(stockQuantityStr);
                
                // Get current user from session
                HttpSession session = request.getSession();
                User user = (User) session.getAttribute("user");
                
                if (user == null) {
                    response.sendRedirect(request.getContextPath() + "/login.jsp");
                    return;
                }
                
                Article article = new Article();
                article.setDescription(description);
                article.setPrice(price);
                article.setExpiryDate(expiryDate);
                article.setStockQuantity(stockQuantity);
                article.setCreatedBy(user.getId());
                
                boolean success;
                if ("/article/edit".equals(path) && idStr != null && !idStr.trim().isEmpty()) {
                    // Edit existing article
                    article.setId(Integer.parseInt(idStr));
                    success = articleDAO.update(article);
                    if (success) {
                        session.setAttribute("message", "Article updated successfully");
                    } else {
                        session.setAttribute("errorMessage", "Failed to update article");
                    }
                } else {
                	// Add new article
                    success = articleDAO.save(article);
                    if (success) {
                        session.setAttribute("message", "Article added successfully");
                    } else {
                        session.setAttribute("errorMessage", "Failed to add article");
                    }
                }
                
                response.sendRedirect(request.getContextPath() + "/articles");
            } catch (NumberFormatException e) {
                request.setAttribute("errorMessage", "Invalid number format");
                request.getRequestDispatcher("/article-form.jsp").forward(request, response);
            } catch (IllegalArgumentException e) {
                request.setAttribute("errorMessage", "Invalid date format. Use YYYY-MM-DD");
                request.getRequestDispatcher("/article-form.jsp").forward(request, response);
            }
        } else {
            response.sendRedirect(request.getContextPath() + "/articles");
        }
    }
}