package co.example.com;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws InterruptedException
    {
        System.out.println( "Hello World!" );
        InMemoryLRUCache<String, String> cache = new InMemoryLRUCache<>(3);

        cache.put("a", "Apple", 2000); // TTL 2 seconds
        cache.put("b", "Banana", 3000);
        cache.put("c", "Banana", 3000);
        cache.put("d", "Banana", 3000);

        System.out.println("a = " + cache.get("a")); // Apple

        Thread.sleep(2500);

        System.out.println("a (after 2.5s) = " + cache.get("a")); // null
        System.out.println("b = " + cache.get("b")); // Banana
    }
}
