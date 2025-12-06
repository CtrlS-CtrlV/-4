import java.util.*;

public class PerformanceBench {
    private static final int ITEMS_COUNT = 100_000;

    public static void runTests() {
        System.out.println("\n=== PERFORMANCE TESTS (" + ITEMS_COUNT + " items) ===");

        List<Integer> arrayList = new ArrayList<>();
        List<Integer> linkedList = new LinkedList<>();
        
        // Заповнення
        for (int i = 0; i < ITEMS_COUNT; i++) {
            arrayList.add(i);
            linkedList.add(i);
        }

        measure("ArrayList Add(Middle)", () -> arrayList.add(ITEMS_COUNT / 2, 999));
        measure("LinkedList Add(Middle)", () -> linkedList.add(ITEMS_COUNT / 2, 999));
        
        measure("ArrayList Get(Middle)", () -> arrayList.get(ITEMS_COUNT / 2));
        measure("LinkedList Get(Middle)", () -> linkedList.get(ITEMS_COUNT / 2));
        Map<Integer, Integer> hashMap = new HashMap<>();
        Map<Integer, Integer> treeMap = new TreeMap<>();

        measure("HashMap Put", () -> {
            for (int i = 0; i < ITEMS_COUNT; i++) hashMap.put(i, i);
        });
        measure("TreeMap Put", () -> {
            for (int i = 0; i < ITEMS_COUNT; i++) treeMap.put(i, i);
        });

        measure("HashMap Get", () -> hashMap.get(ITEMS_COUNT / 2));
        measure("TreeMap Get", () -> treeMap.get(ITEMS_COUNT / 2));
    }

    private static void measure(String name, Runnable task) {
        long start = System.nanoTime();
        task.run();
        long end = System.nanoTime();
        System.out.printf("%-25s : %d ns%n", name, (end - start));
    }
}
