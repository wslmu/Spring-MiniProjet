package com.articlemanager.dao;

import com.articlemanager.model.Article;
import com.articlemanager.util.DatabaseUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ArticleDAO {
    
    public boolean save(Article article) {
        String sql = "INSERT INTO articles (description, price, expiry_date, stock_quantity, created_by) VALUES (?, ?, ?, ?, ?)";
        Connection conn = null;
        PreparedStatement stmt = null;
        boolean success = false;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, article.getDescription());
            stmt.setBigDecimal(2, article.getPrice());
            stmt.setDate(3, article.getExpiryDate());
            stmt.setInt(4, article.getStockQuantity());
            stmt.setInt(5, article.getCreatedBy());
            
            int rowsAffected = stmt.executeUpdate();
            success = rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                DatabaseUtil.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return success;
    }
    
    public boolean update(Article article) {
        String sql = "UPDATE articles SET description = ?, price = ?, expiry_date = ?, stock_quantity = ? WHERE id = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        boolean success = false;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setString(1, article.getDescription());
            stmt.setBigDecimal(2, article.getPrice());
            stmt.setDate(3, article.getExpiryDate());
            stmt.setInt(4, article.getStockQuantity());
            stmt.setInt(5, article.getId());
            
            int rowsAffected = stmt.executeUpdate();
            success = rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                DatabaseUtil.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return success;
    }
    
    public boolean delete(int id) {
        String sql = "DELETE FROM articles WHERE id = ?";
        Connection conn = null;
        PreparedStatement stmt = null;
        boolean success = false;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            
            int rowsAffected = stmt.executeUpdate();
            success = rowsAffected > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (stmt != null) stmt.close();
                DatabaseUtil.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return success;
    }
    
    public Article findById(int id) {
        String sql = "SELECT * FROM articles WHERE id = ?";
        Article article = null;
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.prepareStatement(sql);
            stmt.setInt(1, id);
            rs = stmt.executeQuery();
            
            if (rs.next()) {
                article = mapResultSetToArticle(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                DatabaseUtil.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return article;
    }
    
    public List<Article> findAll() {
        String sql = "SELECT * FROM articles ORDER BY id DESC";
        List<Article> articles = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.prepareStatement(sql);
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                Article article = mapResultSetToArticle(rs);
                articles.add(article);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                DatabaseUtil.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return articles;
    }
    
    public List<Article> search(String description, Double minPrice, Double maxPrice, Date expiryDate, Integer minStock) {
        StringBuilder sqlBuilder = new StringBuilder("SELECT * FROM articles WHERE 1=1");
        List<Object> params = new ArrayList<>();
        
        if (description != null && !description.trim().isEmpty()) {
            sqlBuilder.append(" AND description LIKE ?");
            params.add("%" + description + "%");
        }
        
        if (minPrice != null) {
            sqlBuilder.append(" AND price >= ?");
            params.add(minPrice);
        }
        
        if (maxPrice != null) {
            sqlBuilder.append(" AND price <= ?");
            params.add(maxPrice);
        }
        
        if (expiryDate != null) {
            sqlBuilder.append(" AND expiry_date >= ?");
            params.add(expiryDate);
        }
        
        if (minStock != null) {
            sqlBuilder.append(" AND stock_quantity >= ?");
            params.add(minStock);
        }
        
        sqlBuilder.append(" ORDER BY id DESC");
        
        List<Article> articles = new ArrayList<>();
        Connection conn = null;
        PreparedStatement stmt = null;
        ResultSet rs = null;
        
        try {
            conn = DatabaseUtil.getConnection();
            stmt = conn.prepareStatement(sqlBuilder.toString());
            
            // Set parameters
            for (int i = 0; i < params.size(); i++) {
                Object param = params.get(i);
                int paramIndex = i + 1;
                
                if (param instanceof String) {
                    stmt.setString(paramIndex, (String) param);
                } else if (param instanceof Double) {
                    stmt.setDouble(paramIndex, (Double) param);
                } else if (param instanceof Date) {
                    stmt.setDate(paramIndex, (Date) param);
                } else if (param instanceof Integer) {
                    stmt.setInt(paramIndex, (Integer) param);
                }
            }
            
            rs = stmt.executeQuery();
            
            while (rs.next()) {
                Article article = mapResultSetToArticle(rs);
                articles.add(article);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        } finally {
            try {
                if (rs != null) rs.close();
                if (stmt != null) stmt.close();
                DatabaseUtil.closeConnection(conn);
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        
        return articles;
    }
    
    private Article mapResultSetToArticle(ResultSet rs) throws SQLException {
        Article article = new Article();
        article.setId(rs.getInt("id"));
        article.setDescription(rs.getString("description"));
        article.setPrice(rs.getBigDecimal("price"));
        article.setExpiryDate(rs.getDate("expiry_date"));
        article.setStockQuantity(rs.getInt("stock_quantity"));
        article.setCreatedBy(rs.getInt("created_by"));
        article.setCreatedAt(rs.getTimestamp("created_at"));
        article.setUpdatedAt(rs.getTimestamp("updated_at"));
        return article;
    }
}