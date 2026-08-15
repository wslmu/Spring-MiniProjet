package com.articlemanager.servlet;

import com.articlemanager.dao.ArticleDAO;
import com.articlemanager.model.Article;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.sql.Date;
import java.util.List;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private ArticleDAO articleDAO;
    
    @Override
    public void init() {
        articleDAO = new ArticleDAO();
    }
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String description = request.getParameter("description");
        String minPriceStr = request.getParameter("minPrice");
        String maxPriceStr = request.getParameter("maxPrice");
        String expiryDateStr = request.getParameter("expiryDate");
        String minStockStr = request.getParameter("minStock");
        
        Double minPrice = null;
        Double maxPrice = null;
        Date expiryDate = null;
        Integer minStock = null;
        
        try {
            if (minPriceStr != null && !minPriceStr.trim().isEmpty()) {
                minPrice = Double.parseDouble(minPriceStr);
            }
            
            if (maxPriceStr != null && !maxPriceStr.trim().isEmpty()) {
                maxPrice = Double.parseDouble(maxPriceStr);
            }
            
            if (expiryDateStr != null && !expiryDateStr.trim().isEmpty()) {
                expiryDate = Date.valueOf(expiryDateStr);
            }
            
            if (minStockStr != null && !minStockStr.trim().isEmpty()) {
                minStock = Integer.parseInt(minStockStr);
            }
            
            List<Article> articles = articleDAO.search(description, minPrice, maxPrice, expiryDate, minStock);
            request.setAttribute("articles", articles);
            // Pass search parameters back to the form
            request.setAttribute("searchDescription", description);
            request.setAttribute("searchMinPrice", minPriceStr);
            request.setAttribute("searchMaxPrice", maxPriceStr);
            request.setAttribute("searchExpiryDate", expiryDateStr);
            request.setAttribute("searchMinStock", minStockStr);
            
            request.getRequestDispatcher("/article-list.jsp").forward(request, response);
        } catch (NumberFormatException e) {
            request.setAttribute("errorMessage", "Invalid number format in search parameters");
            request.getRequestDispatcher("/article-list.jsp").forward(request, response);
        } catch (IllegalArgumentException e) {
            request.setAttribute("errorMessage", "Invalid date format. Use YYYY-MM-DD");
            request.getRequestDispatcher("/article-list.jsp").forward(request, response);
        }
    }
    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        doGet(request, response);
    }
}