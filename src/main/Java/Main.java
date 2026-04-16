public class Main {
    public static void main(String[] args) {
        // Custom hardcoded values for testing the LRUCache implementation
        LRUCache<Integer, String> cache = new LRUCache<>(3);

        cache.put(1, "one");
        cache.put(2, "two");
        cache.put(3, "three");

        System.out.println(cache.get(1));   // "one" — also makes 1 most recent
        cache.put(4, "four");               // evicts 2 (was LRU after get(1))

        System.out.println(cache.get(2));   // null — was evicted
        System.out.println(cache.get(3));   // "three"
        System.out.println(cache.get(4));   // "four"

        cache.put(5, "five");               // evicts 1 (now LRU)b
        System.out.println(cache.get(1));   // null — evicted
    }
}

