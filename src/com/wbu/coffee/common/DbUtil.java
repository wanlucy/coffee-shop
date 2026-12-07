package com.wbu.coffee.common;

import com.wbu.coffee.Config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DbUtil {
    public static Connection getConnection() throws SQLException {
        String url = Config.get("db.url");
        String user = Config.get("db.user");
        String pwd = Config.get("db.password");
        return DriverManager.getConnection(url,user,pwd);
    }
}
