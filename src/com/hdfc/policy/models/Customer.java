package com.hdfc.policy.models;

import java.util.Collections;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;

public class Customer {
    private final String customerId;
    private String name;
    private int age;

    private final Map<String, Policy> policies = new ConcurrentHashMap<>();

    public Customer(String customerId, String name, int age) {
        this.customerId = Objects.requireNonNull(customerId);
        this.name = name;
        this.age = age;
    }

    public String getCustomerId() {
        return customerId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public Map<String, Policy> getPolicies() {
        return Collections.unmodifiableMap(policies);
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void addPolicy(Policy policy) {
        policies.put(policy.getPolicyId(), policy);
    }

    public Policy removePolicy(String policyId) {
        return policies.remove(policyId);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Customer)) return false;
        Customer customer = (Customer) o;
        return customerId.equals(customer.customerId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customerId);
    }

    @Override
    public String toString() {
        return String.format("Customer{id=%s, name=%s, age=%d, policies=%d}",
                customerId, name, age, policies.size());
    }
}
