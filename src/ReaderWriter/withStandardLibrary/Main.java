package ReaderWriter.withStandardLibrary;

public class Main {
    static void main() {
        ThreadSafeCache<String, String> cache = new ThreadSafeCache<>();
        // Writes are exclusive
        cache.put("A","a");

        // Multiple reader threads can read concurrently
        System.out.println(cache.get("A"));
    }
}
