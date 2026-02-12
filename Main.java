public class Main {
    public static void main(String[] args) {

        Order order = new Order("Laptop", 2, 300000);
        PriceCalculator priceCalculator = new PriceCalculator();
        double total = priceCalculator.calculateTotalPrice(order);
        System.out.println("Total price: " + total);

        PaymentProcessor paymentProcessor = new PaymentProcessor();
        paymentProcessor.processPayment("VISA");

        OrderNotificationService orderNotificationService = new OrderNotificationService();
        orderNotificationService.sendConfirmationEmail("user@mail.com");


        Employee employee = new Employee("Aray", 200000);

        SalaryCalculator salaryCalculator = new PermanentEmployeeSalary();
        System.out.println("Salary: " + salaryCalculator.calculateSalary(employee));


        Printer printer = new BasicPrinter();
        printer.print("Hello ISP");

        AllInOnePrinter allInOne = new AllInOnePrinter();
        allInOne.print("Print");
        allInOne.scan("Scan");
        allInOne.fax("Fax");


        MessageSender emailSender = new EmailSender();
        NotificationService notificationService = new NotificationService(emailSender);
        notificationService.sendNotification("Hello DIP!");
    }
}


class Order {
    private String productName;
    private int quantity;
    private double price;

    public Order(String productName, int quantity, double price) {
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }
}

class PriceCalculator {
    public double calculateTotalPrice(Order order) {
        return order.getQuantity() * order.getPrice() * 0.9;
    }
}

class PaymentProcessor {
    public void processPayment(String paymentDetails) {
        System.out.println("Payment processed using: " + paymentDetails);
    }
}

class OrderNotificationService {
    public void sendConfirmationEmail(String email) {
        System.out.println("Confirmation email sent to: " + email);
    }
}


class Employee {
    private String name;
    private double baseSalary;

    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    public double getBaseSalary() {
        return baseSalary;
    }
}

interface SalaryCalculator {
    double calculateSalary(Employee employee);
}

class PermanentEmployeeSalary implements SalaryCalculator {
    public double calculateSalary(Employee employee) {
        return employee.getBaseSalary() * 1.2;
    }
}

class ContractEmployeeSalary implements SalaryCalculator {
    public double calculateSalary(Employee employee) {
        return employee.getBaseSalary() * 1.1;
    }
}

class InternEmployeeSalary implements SalaryCalculator {
    public double calculateSalary(Employee employee) {
        return employee.getBaseSalary() * 0.8;
    }
}


interface Printer {
    void print(String content);
}

interface Scanner {
    void scan(String content);
}

interface Fax {
    void fax(String content);
}

class BasicPrinter implements Printer {
    public void print(String content) {
        System.out.println("Printing: " + content);
    }
}

class AllInOnePrinter implements Printer, Scanner, Fax {
    public void print(String content) {
        System.out.println("Printing: " + content);
    }

    public void scan(String content) {
        System.out.println("Scanning: " + content);
    }

    public void fax(String content) {
        System.out.println("Faxing: " + content);
    }
}


interface MessageSender {
    void send(String message);
}

class EmailSender implements MessageSender {
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

class SmsSender implements MessageSender {
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}

class NotificationService {
    private MessageSender sender;

    public NotificationService(MessageSender sender) {
        this.sender = sender;
    }

    public void sendNotification(String message) {
        sender.send(message);
    }
}