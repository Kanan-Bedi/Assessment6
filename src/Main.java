import com.hdfc.policy.models.Customer;
import com.hdfc.policy.services.PolicyService;

public class Main {
    public static void main(String[] args) {
        PolicyService service = PolicyService.getInstance();

        Customer cust1 = new Customer("C001", "Kanan", 30);
        Customer cust2 = new Customer("C002", "Mrunu", 40);

        service.addCustomer(cust1);
        service.addCustomer(cust2);

        service.addPolicyToCustomer("C001", "LIFE", "P001", 10000, 10);
        service.addPolicyToCustomer("C001", "HEALTH", "P002", 8000, 5);
        service.addPolicyToCustomer("C002", "TERM", "P003", 5000, 15);

        System.out.println("Total Maturity for Kanan: " + service.calculateTotalMaturityAmount("C001"));
        System.out.println("Total Maturity for Mrunu: " + service.calculateTotalMaturityAmount("C002"));

        System.out.println("Customers sorted by name:");
        service.getCustomersSortedByName().forEach((name, cust) -> System.out.println(name + " -> " + cust));

        System.out.println("Policies sorted by premium:");
        service.getAllPoliciesSortedByPremium().forEach(System.out::println);

        System.out.println("Exported Data: " + service.exportCustomerData());
    }
}
