package com.wbu.coffee.service;

import com.wbu.coffee.common.DbUtil;
import com.wbu.coffee.dao.ProductDao;
import com.wbu.coffee.model.Product;
import com.wbu.coffee.BusinessException;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class ProductService {
    private final ProductDao productDao = new ProductDao();

    public List<Product> listAllProduct() throws SQLException {
        Connection conn = DbUtil.getConnection();
        try {
            return productDao.findOnSale(conn);
        } finally {
            conn.close();
        }
    }

    /**
     * 下单扣减库存，事务方法
     */
    public void deductStock(Integer productId, int num) throws SQLException {
        Connection conn = null;
        try {
            conn = DbUtil.getConnection();
            // 关闭自动提交，开启事务
            conn.setAutoCommit(false);

            Product p = productDao.getById(conn, productId);
            if (p == null) {
                throw new BusinessException("商品不存在");
            }
            if (p.getStock() < num) {
                throw new BusinessException("商品【" + p.getName() + "】库存不足");
            }
            // 扣库存
            productDao.decreaseStock(conn, productId, num);

            conn.commit();
        } catch (Exception e) {
            if (conn != null) {
                conn.rollback();
            }
            throw new BusinessException("扣库存失败：" + e.getMessage());
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    /**
     * 回补库存（订单失败回滚时调用）
     */
    public void revertStock(Integer productId, int num) throws SQLException {
        Connection conn = null;
        try {
            conn = DbUtil.getConnection();
            conn.setAutoCommit(false);
            productDao.restoreStock(conn, productId, num);
            conn.commit();
        } catch (Exception e) {
            if (conn != null) {
                conn.rollback();
            }
            throw new BusinessException("回补库存失败");
        } finally {
            if (conn != null) {
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }
}
