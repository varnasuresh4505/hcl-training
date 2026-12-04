import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.Period;
import java.time.Duration;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Optional;
class SubscriptionNotFoundException extends RuntimeException 
{
    public SubscriptionNotFoundException(String message) 
    {
        super(message);
    }
}
public class SubscriptionCalculator 
{
    static class Subscription 
    {
        private String id;
        private String customerName;
        private LocalDate startDate;
        private int months;
        public Subscription(String id, String customerName, LocalDate startDate, int months) 
        {
            this.id = id;
            this.customerName = customerName;
            this.startDate = startDate;
            this.months = months;
        }
        public String getId() 
        {
            return id;
        }
        public String getCustomerName() 
        {
            return customerName;
        }
        public LocalDate getStartDate() 
        {
            return startDate;
        }
        public int getMonths() 
        {
            return months;
        }
    }
    public static Optional<Subscription> findSubscription(String id) 
    {
        if(id.equals("S101")) 
        {
            Subscription subscription = new Subscription(
                "S101",
                "Arun",
                LocalDate.now(),
                3
            );
            return Optional.of(subscription);
        }
        return Optional.empty();
    }
    public static void main(String[] args) 
    {
        System.out.println("===== SUBSCRIPTION CALCULATOR =====");
        Optional<String> name = Optional.of("Arun");
        System.out.println("Customer: " + name.get());
        String email = null;
        Optional<String> emailOptional = Optional.ofNullable(email);
        System.out.println("Email: " + emailOptional.orElse("Email not available"));
        Optional<String> emptyValue = Optional.empty();
        System.out.println("Empty value present: " + emptyValue.isPresent());
        Optional<Subscription> result = findSubscription("S101");
        String customer = result
            .map(Subscription::getCustomerName)
            .orElse("Unknown");
        System.out.println("Customer name: " + customer);
        Optional<String> customerId = result
            .flatMap(s -> Optional.of(s.getId()));
        System.out.println("Subscription ID: " + customerId.orElse("Not found"));
        System.out.println("Using orElse: " + result.map(Subscription::getCustomerName).orElse("Default Customer"));
        System.out.println("Using orElseGet: " + result.map(Subscription::getCustomerName).orElseGet(() -> "Guest"));
        try 
        {
            Subscription subscription = findSubscription("S101")
                .orElseThrow(() ->
                    new SubscriptionNotFoundException(
                        "Subscription not found"));
            System.out.println("Found subscription: " + subscription.getId());

        } 
        catch(SubscriptionNotFoundException e) 
        {
            System.out.println(e.getMessage());
        }
        LocalDate today = LocalDate.now();
        LocalDate expiryDate = today.plusMonths(3);
        System.out.println("\n===== DATE CALCULATION =====");
        System.out.println("Start date: " + today);
        System.out.println("Expiry date: " + expiryDate);
        long remainingDays = ChronoUnit.DAYS.between(today, expiryDate);
        System.out.println("Remaining days: " + remainingDays);
        LocalDate graceDate = expiryDate.plusDays(7);
        System.out.println("Grace period ends: " + graceDate);
        LocalDateTime currentDateTime = LocalDateTime.now();
        System.out.println("\n===== DATE AND TIME =====");
        System.out.println("Current date and time: " + currentDateTime);
        ZonedDateTime istTime = ZonedDateTime.now(ZoneId.of("Asia/Kolkata"));
        ZonedDateTime utcTime = istTime.withZoneSameInstant(ZoneId.of("UTC"));
        System.out.println("IST time: " + istTime);
        System.out.println("UTC time: " + utcTime);
        LocalTime startTime = LocalTime.of(9, 0);
        LocalTime endTime = LocalTime.of(17, 0);
        Duration duration = Duration.between(startTime, endTime);
        System.out.println("Working hours: " + duration.toHours());
        LocalDate joiningDate = LocalDate.of(2025, 1, 1);
        Period period = Period.between(joiningDate, today);
        System.out.println("Years: " + period.getYears());
        System.out.println("Months: " + period.getMonths());
        System.out.println("Days: " + period.getDays());
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        System.out.println("Formatted date: " + today.format(formatter));
    }
}
