package com.wbu.coffee.dao;

import com.wbu.coffee.BusinessException;
import com.wbu.coffee.model.Product;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ProductDao {
    public static final String BASE_COLUMNS = "id,name,category,price,stock,status";

    public List<Product> findOnSale(Connection conn) throws SQLException {
        List<Product> list = new ArrayList<>();
        String sql = "SELECT " + BASE_COLUMNS + " FROM t_product WHERE status = 1";
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Product p = new Product();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setCategory(rs.getString("category"));
                p.setPrice(rs.getBigDecimal("price"));
                p.setStock(rs.getInt("stock"));
                p.setStatus(rs.getInt("status"));
                list.add(p);
            }
        }
        return list;
    }

    public Product getById(Connection conn, Integer productId) throws SQLException {
        String sql = "SELECT " + BASE_COLUMNS + " FROM t_product WHERE id=?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, productId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Product p = new Product();
                p.setId(rs.getInt("id"));
                p.setName(rs.getString("name"));
                p.setCategory(rs.getString("category"));
                p.setPrice(rs.getBigDecimal("price"));
                p.setStock(rs.getInt("stock"));
                p.setStatus(rs.getInt("status"));
                return p;
            }
        }
        return null;
    }

    public void decreaseStock(Connection conn, int productId, int qty) throws SQLException {
        String sql = "UPDATE t_product SET stock = stock - ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, qty);
            ps.setInt(2, productId);
            int affected = ps.executeUpdate();
            if (affected == 0) {
                throw new BusinessException("库存扣减失败；商品 id=" + productId);
            }
        }
    }

    public void restoreStock(Connection conn, int productId, int qty) throws SQLException {
        String sql = "UPDATE t_product SET stock = stock + ? WHERE id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, qty);
            ps.setInt(2, productId);
            ps.executeUpdate();
        }
    }
}
