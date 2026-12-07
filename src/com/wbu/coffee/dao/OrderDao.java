package com.wbu.coffee.dao;

import com.wbu.coffee.model.Order;
import com.wbu.coffee.model.OrderItem;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class OrderDao {

    // 新增订单，返回自动生成的订单id
    public Long insertOrder(Connection conn, Order order) throws SQLException{
        String sql = "INSERT INTO t_order(total_price,create_time) VALUES (?,NOW())";
        try(PreparedStatement ps = conn.prepareStatement(sql, PreparedStatement.RETURN_GENERATED_KEYS)){
            ps.setBigDecimal(1, order.getTotalPrice());
            ps.executeUpdate();
            ResultSet rs = ps.getGeneratedKeys();
            if(rs.next()){
                return rs.getLong(1);
            }
        }
        return null;
    }

    // 新增订单项
    public void insertOrderItem(Connection conn, OrderItem item) throws SQLException{
        String sql = "INSERT INTO t_order_item(order_id,product_id,count,sub_price) VALUES (?,?,?,?)";
        try(PreparedStatement ps = conn.prepareStatement(sql)){
            ps.setLong(1, item.getOrderId());
            ps.setInt(2, item.getProductId());
            ps.setInt(3, item.getCount());
            ps.setBigDecimal(4, item.getSubPrice());
            ps.executeUpdate();
        }
    }

    // 查询全部订单（简单查询）
    public List<Order> listAll(Connection conn) throws SQLException{
        List<Order> list = new ArrayList<>();
        String sql = "SELECT id,total_price,create_time FROM t_order ORDER BY create_time DESC";
        try(PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()){
            while(rs.next()){
                Order o = new Order();
                o.setId(rs.getLong("id"));
                o.setTotalPrice(rs.getBigDecimal("total_price"));
                o.setCreateTime(rs.getTimestamp("create_time"));
                list.add(o);
            }
        }
        return list;
    }
}
