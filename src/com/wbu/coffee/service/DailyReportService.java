package com.wbu.coffee.service;

import com.wbu.coffee.common.DbUtil;
import com.wbu.coffee.dao.DailyReportDao;
import com.wbu.coffee.model.DailyReport;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.List;

public class DailyReportService {
    private final DailyReportDao dailyReportDao = new DailyReportDao();

    public List<DailyReport> getDailyReport() throws SQLException {
        Connection conn = DbUtil.getConnection();
        try {
            return dailyReportDao.statDailySales(conn);
        } finally {
            conn.close();
        }
    }
}
