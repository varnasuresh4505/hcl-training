import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.Supplier;
public class FilterEngine 
{
    static class Product 
    {
        private String name;
        private String category;
        private double price;
        private boolean inStock;

        Product() 
        {
            this("Default Product", "General", 500, true);
        }

        Product(String name, String category, double price, boolean inStock) 
        {
            this.name = name;
            this.category = category;
            this.price = price;
            this.inStock = inStock;
        }

        public String getName() 
        {
            return name;
        }

        public String getCategory() 
        {
            return category;
        }

        public double getPrice() 
        {
            return price;
        }

        public boolean isInStock() 
        {
            return inStock;
        }

        @Override
        public String toString() 
        {
            return name + " - " + category + " - Rs." + price;
        }
    }
    public static void main(String[] args) 
    {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Laptop", "Electronics", 50000, true));
        products.add(new Product("Mouse", "Electronics", 500, true));
        products.add(new Product("Chair", "Furniture", 2000, false));
        products.add(new Product("Keyboard", "Electronics", 1000, true));
        products.add(new Product("Table", "Furniture", 3000, true));
        double maxPrice = 2000;
        Predicate<Product> priceFilter = p -> p.getPrice() <= maxPrice; 
        Predicate<Product> categoryFilter = p -> p.getCategory().equals("Electronics");
        Predicate<Product> stockFilter = Product::isInStock;
        Predicate<Product> finalFilter = priceFilter.and(categoryFilter).and(stockFilter);
        System.out.println("Filtered Products:");
        for(Product p : products) 
        {
            if(finalFilter.test(p)) 
            {
                System.out.println(p);
            }
        }

        Predicate<Product> availableOrCheap = stockFilter.or(priceFilter);
        Predicate<Product> unavailable = stockFilter.negate();
        Function<Product, String> getName = Product::getName;
        Function<String, String> uppercase = String::toUpperCase;
        Function<Product, String> nameTransformation = getName.andThen(uppercase);
        System.out.println("\nUppercase Product Names:");
        for(Product p : products) 
        {
            System.out.println(nameTransformation.apply(p));
        }
        Function<Integer, Integer> multiplyByTwo = n -> n * 2;
        Function<Integer, Integer> addFive = n -> n + 5;
        Function<Integer, Integer> combined = multiplyByTwo.compose(addFive);
        System.out.println("\nFunction compose result: " + combined.apply(10));
        Consumer<Product> printProduct = System.out::println;
        System.out.println("\nAll Products:");
        products.forEach(printProduct);
        Supplier<Product> defaultProduct = Product::new;
        System.out.println("\nDefault Product:");
        System.out.println(defaultProduct.get());
        Discount discount = price -> price * 0.10;
        System.out.println("\nDiscount: Rs." + discount.calculate(1000));
        Function<String, Integer> number = Integer::parseInt;
        Consumer<String> printer = System.out::println;
        Function<String, String> convert = String::toUpperCase;
        Supplier<ArrayList<String>> newList = ArrayList::new;
        System.out.println("\nMethod Reference Examples:");
        System.out.println(number.apply("100"));
        printer.accept("Hello Java");
        System.out.println(convert.apply("functional programming"));
        System.out.println("New list created: " + newList.get());
    }
    @FunctionalInterface
    interface Discount 
    {
        double calculate(double price);
    }
}
