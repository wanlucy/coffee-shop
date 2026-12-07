package com.wbu.coffee.dao;

import com.wbu.coffee.model.DailyReport;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DailyReportDao {
    public List<DailyReport> statDailySales(Connection conn) throws SQLException {
        List<DailyReport> list = new ArrayList<>();
        String sql = "SELECT DATE(create_time) report_date, " +
                "COUNT(id) order_count, " +
                "SUM(total_price) total_amount " +
                "FROM t_order " +
                "GROUP BY DATE(create_time) " +
                "ORDER BY report_date DESC";

        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                DailyReport dr = new DailyReport();
                dr.setReportDate(rs.getDate("report_date").toLocalDate());
                dr.setOrderCount(rs.getInt("order_count"));
                dr.setTotalAmount(rs.getBigDecimal("total_amount"));
                dr.setTopCategory("");
                dr.setStatDetail("");
                list.add(dr);
            }
        }
        return list;
    }
}
