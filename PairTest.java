
public class PairTest {
    public static void main(String[] args) {
        System.out.println("--- Testing Pair Class ---");
        
         Pair<String, Integer> wordCount = new Pair<>();
         wordCount.put("hello", 5);
         System.out.println("Key: " + wordCount.getKey());   // ควรจะได้ "hello"
         System.out.println("Value: " + wordCount.getValue()); // ควรจะได้ 5

         Pair<Product, Boolean> productStatus = new Pair<>();
         Product apple = new Product("p1", "Apple", "Fruit", 10.0, 50);
         productStatus.put(apple, true);
         System.out.println("Product: " + productStatus.getKey().name()); // ควรจะได้ "Apple"
         System.out.println("Is Available: " + productStatus.getValue()); // ควรจะได้ true
    }
}