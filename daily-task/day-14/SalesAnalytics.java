import java.util.*;
import java.util.stream.Collectors;
public class SalesAnalytics 
{
    static class Order 
    {
        String customer, category, status;
        double amount;
        List<String> products;
        Order(String customer, String category, String status, double amount, List<String> products) 
        {
            this.customer = customer;
            this.category = category;
            this.status = status;
            this.amount = amount;
            this.products = products;
        }
    }
    public static void main(String[] args) 
    {
        List<Order> orders = new ArrayList<>();
        String[] customers = {"John", "Bob", "Alex", "David"};
        String[] categories = {"Electronics", "Books", "Clothing"};
        String[] statuses = {"COMPLETED", "PENDING"};
        for(int i = 0; i < 1000; i++) 
        {
            orders.add(new Order(
                customers[i % 4],
                categories[i % 3],
                statuses[i % 2],
                500 + (i % 10) * 100,
                List.of("Laptop", "Book", "Mouse")
            ));
        }

        Map<String, Double> revenue = orders.stream()
            .collect(Collectors.groupingBy(
                o -> o.category,
                Collectors.summingDouble(o -> o.amount)
            ));

        System.out.println("Revenue by Category: " + revenue);
        orders.stream()
            .collect(Collectors.groupingBy(
                o -> o.customer,
                Collectors.summingDouble(o -> o.amount)
            ))
            .entrySet().stream()
            .sorted(Map.Entry.<String, Double>comparingByValue().reversed())
            .limit(3)
            .forEach(System.out::println);
        Map<String, List<Order>> byStatus = orders.stream()
            .collect(Collectors.groupingBy(o -> o.status));
        System.out.println("Orders by Status: " + 
            byStatus.entrySet().stream()
                .collect(Collectors.toMap(
                    e -> e.getKey(),
                    e -> e.getValue().size()
                )));
        Map<Boolean, List<Order>> partition = orders.stream()
            .collect(Collectors.partitioningBy(
                o -> o.status.equals("COMPLETED")
            ));
        System.out.println("Completed: " + partition.get(true).size());
        System.out.println("Other: " + partition.get(false).size());
        double averageBasket = orders.stream()
            .mapToInt(o -> o.products.size())
            .average().orElse(0);
        System.out.println("Average Basket Size: " + averageBasket);
        String products = orders.stream()
            .flatMap(o -> o.products.stream())
            .distinct()
            .collect(Collectors.joining(", "));
        System.out.println("Products: " + products);
        long count = orders.stream()
            .filter(o -> o.amount > 1000)
            .count();
        boolean exists = orders.stream()
            .anyMatch(o -> o.amount > 1500);
        double total = orders.stream()
            .map(o -> o.amount)
            .reduce(0.0, Double::sum);
        System.out.println("Orders above 1000: " + count);
        System.out.println("Has order above 1500: " + exists);
        System.out.println("Total Revenue: " + total);
        Map<String, Double> customerMap = orders.stream()
            .collect(Collectors.toMap(
                o -> o.customer + "-" + orders.indexOf(o),
                o -> o.amount
            ));
        DoubleSummaryStatistics summary = orders.stream()
            .collect(Collectors.summarizingDouble(o -> o.amount));
            
        System.out.println("Order Map Size: " + customerMap.size());
        System.out.println("Summary: " + summary);
        long start = System.nanoTime();
        double sequential = orders.stream()
            .mapToDouble(o -> heavyCalculation(o.amount))
            .sum();
        long sequentialTime = System.nanoTime() - start;
        start = System.nanoTime();
        double parallel = orders.parallelStream()
            .mapToDouble(o -> heavyCalculation(o.amount))
            .sum();
        long parallelTime = System.nanoTime() - start;
        System.out.println("Sequential Time: " + sequentialTime / 1_000_000 + " ms");
        System.out.println("Parallel Time: " + parallelTime / 1_000_000 + " ms");
        System.out.println("Results Match: " +
            (Math.abs(sequential - parallel) < 0.001));
    }
    static double heavyCalculation(double amount) 
    {
        double result = amount;
        for(int i = 0; i < 10000; i++) 
        {
            result = Math.sqrt(result + i);
        }
        return result;
    }
}

