package com.hdfc.policy.services;

import com.hdfc.policy.exceptions.CustomerNotFoundException;
import com.hdfc.policy.exceptions.PolicyNotFoundException;
import com.hdfc.policy.factory.PolicyFactory;
import com.hdfc.policy.models.Customer;
import com.hdfc.policy.models.Policy;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

public class PolicyService {

    private final Map<String, Customer> customerMap = new ConcurrentHashMap<>();

    private PolicyService() {}

    private static class Holder {
        private static final PolicyService INSTANCE = new PolicyService();
    }

    public static PolicyService getInstance() {
        return Holder.INSTANCE;
    }

    public void addCustomer(Customer customer) {
        customerMap.put(customer.getCustomerId(), customer);
    }

    public void removeCustomer(String customerId) {
        if (customerMap.remove(customerId) == null) {
            throw new CustomerNotFoundException("Customer not found: " + customerId);
        }
    }

    public void addPolicyToCustomer(String customerId, String policyType, String policyId, double premium, int termYears) {
        Customer customer = customerMap.get(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer not found: " + customerId);

        Policy policy = PolicyFactory.createPolicy(policyType, policyId, premium, termYears);
        customer.addPolicy(policy);
    }

    public void removePolicyFromCustomer(String customerId, String policyId) {
        Customer customer = customerMap.get(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer not found: " + customerId);
        Policy removed = customer.removePolicy(policyId);
        if (removed == null) throw new PolicyNotFoundException("Policy not found: " + policyId);
    }

    public double calculateTotalMaturityAmount(String customerId) {
        Customer customer = customerMap.get(customerId);
        if (customer == null) throw new CustomerNotFoundException("Customer not found: " + customerId);
        return customer.getPolicies().values().stream()
                .mapToDouble(Policy::calculateMaturityAmount)
                .sum();
    }

    public List<Customer> listAllCustomers() {
        return new ArrayList<>(customerMap.values());
    }

    public Map<String, Customer> getCustomersSortedByName() {
        TreeMap<String, Customer> sorted = new TreeMap<>();
        customerMap.values().forEach(c -> sorted.put(c.getName(), c));
        return sorted;
    }

    public List<Policy> getAllPoliciesSortedByPremium() {
        List<Policy> allPolicies = new ArrayList<>();
        customerMap.values().forEach(c -> allPolicies.addAll(c.getPolicies().values()));
        allPolicies.sort(Comparator.comparingDouble(Policy::getPremiumAmount));
        return allPolicies;
    }

    public void iteratePoliciesByKeySet() {
        for (Customer customer : customerMap.values()) {
            for (String policyId : customer.getPolicies().keySet()) {
                System.out.println("Policy ID: " + policyId);
            }
        }
    }

    public void iteratePoliciesByEntrySet() {
        for (Customer customer : customerMap.values()) {
            for (Map.Entry<String, Policy> entry : customer.getPolicies().entrySet()) {
                System.out.println("Policy ID: " + entry.getKey() + ", Policy: " + entry.getValue());
            }
        }
    }

    public void iteratePoliciesByForEach() {
        customerMap.values().forEach(customer ->
                customer.getPolicies().forEach((policyId, policy) ->
                        System.out.println("Policy ID: " + policyId + ", Policy: " + policy)
                )
        );
    }

    public Map<String, List<String>> exportCustomerData() {
        Map<String, List<String>> exportMap = new HashMap<>();
        customerMap.values().forEach(customer -> {
            List<String> policyIds = new ArrayList<>(customer.getPolicies().keySet());
            exportMap.put(customer.getName(), policyIds);
        });
        return exportMap;
    }
}
