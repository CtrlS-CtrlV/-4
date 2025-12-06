import java.util.*;
import java.util.stream.Collectors;

public class StoreManager {
    // 1. ArrayList: Основний список для швидкого доступу за індексом
    private List<Product> productList = new ArrayList<>();

    // 2. HashMap: Для миттєвого пошуку товару за ID 
    private Map<Integer, Product> productMap = new HashMap<>();

    // 3. HashSet: Для зберігання унікальних категорій
    private Set<String> categories = new HashSet<>();

    // 4. LinkedList: Історія операцій 
    private List<String> actionLog = new LinkedList<>();

    // 5. TreeSet: Автоматично відсортований список цін
    private Set<Double> priceCatalog = new TreeSet<>();

    // 6. TreeMap: Товари, відсортовані за назвою (Key: Name, Value: Product)
    private Map<String, Product> sortedByNameCache = new TreeMap<>();

    public void addProduct(Product p) {
        productList.add(p);
        productMap.put(p.getId(), p);
        categories.add(p.getCategory());
        priceCatalog.add(p.getPrice());
        sortedByNameCache.put(p.getName(), p);
        actionLog.add("Added: " + p.getName());
    }

    public void deleteProduct(int id) {
        // Optional: Безпечний пошук
        findProductById(id).ifPresentOrElse(p -> {
            productList.remove(p);
            productMap.remove(id);
            sortedByNameCache.remove(p.getName());
            actionLog.add("Deleted ID: " + id);
        }, () -> actionLog.add("Failed delete: ID " + id + " not found"));
    }

    public Optional<Product> findProductById(int id) {
        // HashMap повертає null, якщо ключа немає, обгортаємо в Optional
        return Optional.ofNullable(productMap.get(id));
    }
    public void printSortedByPriceThenName() {
        System.out.println("\n--- Sorting: Price ASC, then Name ---");
        Comparator<Product> complexComparator = Comparator
                .comparing(Product::getPrice)
                .thenComparing(Product::getName);
        
        productList.stream()
                .sorted(complexComparator)
                .forEach(System.out::println);
    }

    public void showStatistics() {
        System.out.println("\n--- Stream API Stats ---");
        
        List<String> expensiveTech = productList.stream()
                .filter(p -> p.getCategory().equals("Electronics"))
                .filter(p -> p.getPrice() > 1000)
                .map(Product::getName)
                .collect(Collectors.toList());
        System.out.println("Expensive Electronics: " + expensiveTech);

        double avgPrice = productList.stream()
                .mapToDouble(Product::getPrice)
                .average()
                .orElse(0.0);
        System.out.println("Average Price: " + avgPrice);

        // 3. Grouping
        Map<String, Long> countByCat = productList.stream()
                .collect(Collectors.groupingBy(Product::getCategory, Collectors.counting()));
        System.out.println("Products per Category: " + countByCat);
    }
}
