import java.util.concurrent.*;
public class PriceAggregator 
{
    static String getPrice(String supplier, int price) 
    {
        try 
        {
            Thread.sleep(1500);
        } 
        catch(InterruptedException e) 
        {
            Thread.currentThread().interrupt();
            return "Task interrupted";
        }
        if(supplier.equals("Supplier C")) 
        {
            throw new RuntimeException("Supplier unavailable");
        }
        return supplier + ": Rs." + price;
    }
    public static void main(String[] args) throws Exception 
    {   
        System.out.println("--SEQUENTIAL--");
        long start = System.currentTimeMillis();
        System.out.println(getSafePrice("Supplier A", 100));
        System.out.println(getSafePrice("Supplier B", 120));
        System.out.println(getSafePrice("Supplier C", 150));
        long sequentialTime = System.currentTimeMillis() - start;
        System.out.println("\n--EXECUTOR SERVICE--");
        ExecutorService executor = Executors.newFixedThreadPool(3);
        start = System.currentTimeMillis();
        Callable<String> task1 = () -> getPrice("Supplier A", 100);
        Callable<String> task2 = () -> getPrice("Supplier B", 120);
        Callable<String> task3 = () -> getPrice("Supplier C", 150);
        Future<String> f1 = executor.submit(task1);
        Future<String> f2 = executor.submit(task2);
        Future<String> f3 = executor.submit(task3);
        System.out.println(f1.get());
        System.out.println(f2.get());
        try 
        {
            System.out.println(f3.get());
        } 
        catch(ExecutionException e) 
        {
            System.out.println("Supplier C failed: " + e.getCause().getMessage());
        }
        long executorTime = System.currentTimeMillis() - start;
        executor.shutdown();
        System.out.println("\n--COMPLETABLE FUTURE--");
        start = System.currentTimeMillis();
        CompletableFuture<String> c1 = CompletableFuture.supplyAsync(() -> getPrice("Supplier A", 100));
        CompletableFuture<String> c2 = CompletableFuture.supplyAsync(() -> getPrice("Supplier B", 120));
        CompletableFuture<String> c3 = CompletableFuture.supplyAsync(() -> getPrice("Supplier C", 150))
                .exceptionally(e -> "Supplier C failed. Using Rs.0");
        CompletableFuture.allOf(c1, c2, c3).join();
        System.out.println(c1.join());
        System.out.println(c2.join());
        System.out.println(c3.join());
        long futureTime = System.currentTimeMillis() - start;
        System.out.println("\n--TIMING COMPARISON--");
        System.out.println("Sequential: " + sequentialTime + " ms");
        System.out.println("ExecutorService: " + executorTime + " ms");
        System.out.println("CompletableFuture: " + futureTime + " ms");
        System.out.println("\nProgram completed.");
    }
    static String getSafePrice(String supplier, int price) 
    {
        try 
        {
            return getPrice(supplier, price);
        } 
        catch(RuntimeException e) 
        {
            return supplier + " failed. Using Rs.0";
        }
    }
}
