package Dorofeevtask13;

public class WarehouseApp {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();
        Product product1 = new Product(101, "Ноутбук", 75000.0, 5);
        Product product2 = new Product(102, "Мышь", 1500.0, 20);
        Product product3 = new Product(103, "Клавиатура", 3500.0, 15);
        warehouse.addProduct(product1, "Электроника");
        warehouse.addProduct(product2, "Электроника");
        warehouse.addProduct(product3, "Электроника");

        String report = ReportGenerator.generateReport(warehouse);
        System.out.println(report);
        String statistics = warehouse.getStatistics();
        System.out.println(statistics);
        warehouse.removeProduct(product1.getId());
        String report2 = ReportGenerator.generateReport(warehouse);
        System.out.println(report2);
        System.out.println(warehouse.getProduct(102)); //тестирование
    }
}
