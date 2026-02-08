package Dorofeevtask13;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeSet;

public class Warehouse {
    private HashMap<Integer, Product> productMap;
    private ArrayList<Product> productList;
    private TreeSet<String> categories;

    public Warehouse() {
        productMap = new HashMap<>();
        productList = new ArrayList<>();
        categories = new TreeSet<>();
    }

    public void addProduct(Product product, String category) {
        productMap.put(product.getId(), product);
        productList.add(product);
        categories.add(category);
    }

    public boolean removeProduct(Integer id) {
        Product product = productMap.remove(id);
        if (product != null) {
            productList.remove(product);
            return true;
        }
        return false;
    }

    public Product getProduct(Integer id) {
        return productMap.get(id);
    }

    public ArrayList<Product> getProductList() {
        return productList;
    }

    public String getStatistics() {
        Integer totalProducts = productList.size();
        Integer totalQuantity = 0;
        Double totalValue = 0.0;
        for (Product product : productList) {
            totalQuantity += product.getQuantity();
            totalValue += product.getPrice() * product.getQuantity();
        }
        Double averageValue = totalValue / totalQuantity;
        StringBuilder statistics = new StringBuilder();
        statistics.append("СТАТИСТИКА:").append("\n")
                .append("Кол-во различных товаров: ").append(totalProducts).append("\n")
                .append("Общее кол-во единиц товаров: ").append(totalQuantity).append("\n")
                .append("Общая стоимость товаров: ").append(totalValue).append("\n")
                .append("Средняя цена единицы товара: ").append(averageValue).append("\n");
        return statistics.toString();
    }
}
