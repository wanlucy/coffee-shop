import com.wbu.coffee.model.DailyReport;
import com.wbu.coffee.model.Order;
import com.wbu.coffee.model.OrderItem;
import com.wbu.coffee.model.Product;
import com.wbu.coffee.service.DailyReportService;
import com.wbu.coffee.service.OrderService;
import com.wbu.coffee.service.ProductService;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductService productService = new ProductService();
        OrderService orderService = new OrderService();
        DailyReportService reportService = new DailyReportService();

        while (true) {
            System.out.println("===== 咖啡收银管理系统 =====");
            System.out.println("1. 查询所有商品");
            System.out.println("2. 下单购买");
            System.out.println("3. 查询全部订单");
            System.out.println("4. 查看每日销售报表");
            System.out.println("0. 退出");
            System.out.print("请输入选项：");
            int op = sc.nextInt();
            try {
                if (op == 1) {
                    List<Product> list = productService.listAllProduct();
                    System.out.println("\n-----商品列表-----");
                    for (Product p : list) {
                        System.out.printf("id:%d | 名称:%s | 单价:%.2f | 库存:%d\n",
                                p.getId(), p.getName(), p.getPrice(), p.getStock());
                    }
                } else if (op == 2) {
                    List<OrderItem> itemList = new ArrayList<>();
                    while (true) {
                        System.out.print("输入商品id（输入-1结束选购）：");
                        int pid = sc.nextInt();
                        if (pid == -1) break;
                        System.out.print("购买数量：");
                        int cnt = sc.nextInt();
                        OrderItem item = new OrderItem();
                        item.setProductId(pid);
                        item.setCount(cnt);
                        itemList.add(item);
                    }
                    if (!itemList.isEmpty()) {
                        orderService.createOrder(itemList);
                        System.out.println("✅ 下单成功！");
                    } else {
                        System.out.println("未选购任何商品");
                    }
                } else if (op == 3) {
                    List<Order> orderList = orderService.listOrder();
                    System.out.println("\n-----订单列表-----");
                    for (Order o : orderList) {
                        System.out.printf("订单id:%d | 总价:%.2f | 下单时间:%s\n",
                                o.getId(), o.getTotalPrice(), o.getCreateTime());
                    }
                } else if (op == 4) {
                    List<DailyReport> reports = reportService.getDailyReport();
                    System.out.println("\n-----每日销售报表-----");
                    for (DailyReport dr : reports) {
                        System.out.printf("日期:%s | 订单数:%d | 营业额:%.2f\n",
                                dr.getReportDate(), dr.getOrderCount(), dr.getTotalAmount());
                    }
                } else if (op == 0) {
                    System.out.println("程序退出");
                    break;
                } else {
                    System.out.println("选项无效！");
                }
            } catch (SQLException e) {
                System.out.println("❌数据库异常：" + e.getMessage());
            } catch (Exception e) {
                System.out.println("❌业务异常：" + e.getMessage());
            }
            System.out.println();
        }
        sc.close();
    }
}
