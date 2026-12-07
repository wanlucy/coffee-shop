# coffee-shop
Java 控制台咖啡点餐系统

## 项目介绍
基于 Java + MySQL 实现的控制台点餐项目，包含商品管理、下单、订单查询、销售日报统计功能。

## 目录结构
src
└── com/wbu/coffee
├── common
├── dao
├── model
└── service
├── Main.java
└── config.properties
lib         # mysql 驱动 jar 包

## 环境
- JDK 1.8+
- MySQL 8.0

## 运行步骤
1. 修改 config.properties，填写自己数据库的地址、账号、密码
2. 在MySQL中手动建立项目所需数据表
3. 运行 Main.main() 启动程序

## 功能
- 商品展示
- 下单操作
- 订单信息查看
- 销售日报统计
