package com.wbu.coffee.service;

import com.wbu.coffee.BusinessException;
import com.wbu.coffee.common.DbUtil;
import com.wbu.coffee.dao.OrderDao;
import com.wbu.coffee.dao.ProductDao;
import com.wbu.coffee.model.Order;
import com.wbu.coffee.model.OrderItem;
import com.wbu.coffee.model.Product;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class OrderService {
    private final OrderDao orderDao = new OrderDao();
    private final ProductDao productDao = new ProductDao();

    /**
     * 下单：整体事务，所有商品库存扣减 + 插入订单和订单项，要么全部成功，要么全部回滚
     */
    public void createOrder(List<OrderItem> itemList) throws SQLException {
        Connection conn = null;
        try {
            conn = DbUtil.getConnection();
            conn.setAutoCommit(false);

            // 1. 循环校验库存 + 扣库存
            BigDecimal total = BigDecimal.ZERO;
            for(OrderItem item : itemList){
                Product p = productDao.getById(conn, item.getProductId());
                if(p == null){
                    throw new BusinessException("商品id："+item.getProductId()+"不存在");
                }
                if(p.getStock() < item.getCount()){
                    throw new BusinessException("【"+p.getName()+"】库存不足");
                }
                // 小计
                BigDecimal sub = p.getPrice().multiply(new BigDecimal(item.getCount()));
                item.setSubPrice(sub);
                total = total.add(sub);

                // 扣库存
                productDao.decreaseStock(conn, item.getProductId(), item.getCount());
            }

            // 2. 插入订单主表
            Order order = new Order();
            order.setTotalPrice(total);
            Long orderId = orderDao.insertOrder(conn, order);

            // 3. 插入每一条订单项
            for(OrderItem item : itemList){
                item.setOrderId(orderId);
                orderDao.insertOrderItem(conn, item);
            }

            // 全部没问题，提交事务
            conn.commit();
        }catch (Exception e){
            if(conn != null){
                conn.rollback();
            }
            throw new BusinessException("下单失败："+e.getMessage());
        }finally {
            if(conn != null){
                conn.setAutoCommit(true);
                conn.close();
            }
        }
    }

    public List<Order> listOrder() throws SQLException{
        Connection conn = DbUtil.getConnection();
        try{
            return orderDao.listAll(conn);
        }finally {
            conn.close();
        }
    }
}
