public class CacheTest {
    public static void main(String[] args) {
        System.out.println("=== Тестирование Cache<Integer> ===");
        Cache<Integer> intCache = new Cache<>(3);
        
        System.out.println("\n1. Добавление элементов:");
        intCache.add(1);
        intCache.add(2);
        intCache.add(3);
        System.out.println("Размер кэша после добавления 1,2,3: " + intCache.size());
        
        intCache.add(4);
        System.out.println("Размер кэша после добавления 4: " + intCache.size());
        System.out.println("Первый элемент: " + intCache.getFirst());
        System.out.println("Последний элемент: " + intCache.getLast());
        
        System.out.println("\n2. Проверка exists и remove:");
        System.out.println("Элемент 2 существует: " + intCache.exists(2));
        System.out.println("Удаление элемента 2: " + intCache.remove(2));
        System.out.println("Элемент 2 существует после удаления: " + intCache.exists(2));
        
        System.out.println("\n3. Доступ по индексу:");
        for (int i = 0; i < intCache.size(); i++) {
            System.out.println("Элемент по индексу " + i + ": " + intCache.getItemByIndex(i));
        }
        
        System.out.println("\n=== Тестирование Cache<String> ===");
        Cache<String> stringCache = new Cache<>(2);
        stringCache.add("Hello");
        stringCache.add("World");
        stringCache.add("Java");
        
        System.out.println("Первый элемент: " + stringCache.getFirst());
        System.out.println("Последний элемент: " + stringCache.getLast());
    }
}
