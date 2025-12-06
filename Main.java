public class Main {
    public static void main(String[] args) {
        StoreManager store = new StoreManager();

        // Заповнення даними
        store.addProduct(new Product(1, "Laptop", "Electronics", 1200.0));
        store.addProduct(new Product(2, "Smartphone", "Electronics", 800.0));
        store.addProduct(new Product(3, "Table", "Furniture", 150.0));
        store.addProduct(new Product(4, "Chair", "Furniture", 85.0));
        store.addProduct(new Product(5, "Headphones", "Electronics", 150.0)); // Same price as Table

        // Демонстрація Optional
        System.out.println("Find ID 1: " + store.findProductById(1).orElse(null));
        System.out.println("Find ID 99: " + store.findProductById(99).orElse(null)); // returns null safely

        // Сортування
        store.printSortedByPriceThenName();
        store.showStatistics();

        // Тести продуктивності
        PerformanceBench.runTests();
    }
}
