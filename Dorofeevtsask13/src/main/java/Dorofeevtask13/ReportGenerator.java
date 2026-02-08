package Dorofeevtask13;

public class ReportGenerator {
    public static String generateReport(Warehouse warehouse) {
        StringBuilder report = new StringBuilder();
        report.append("ТОВАРЫ НА СКЛАДЕ:\n");
        Integer index = 1;
        for (Product product : warehouse.getProductList()) {
            report.append(index++).append(". ").append("[ID: ").append(product.getId()).append("] ")
                    .append(product.getName()).append(" - ").append(product.getPrice()).append(" ₽ x ")
                    .append(product.getQuantity()).append(" шт. = ").append(product.getQuantity() * product.getPrice()).append(" ₽\n");
        }
        return report.toString();
    }
}
