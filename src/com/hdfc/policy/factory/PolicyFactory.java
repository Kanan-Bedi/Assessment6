package com.hdfc.policy.factory;

import com.hdfc.policy.models.*;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;

public class PolicyFactory {

    private static final Map<String, Function<PolicyData, Policy>> registry = new ConcurrentHashMap<>();

    static {
        register("LIFE", data -> new LifeInsurancePolicy(data.policyId, data.premiumAmount, data.termYears));
        register("HEALTH", data -> new HealthInsurancePolicy(data.policyId, data.premiumAmount, data.termYears));
        register("TERM", data -> new TermInsurancePolicy(data.policyId, data.premiumAmount, data.termYears));
    }

    public static void register(String type, Function<PolicyData, Policy> creator) {
        registry.put(type.toUpperCase(), creator);
    }

    public static Policy createPolicy(String type, String policyId, double premium, int termYears) {
        Function<PolicyData, Policy> creator = registry.get(type.toUpperCase());
        if (creator == null) throw new IllegalArgumentException("Unknown policy type: " + type);
        return creator.apply(new PolicyData(policyId, premium, termYears));
    }

    // Helper class for input params
    private static class PolicyData {
        String policyId;
        double premiumAmount;
        int termYears;

        PolicyData(String policyId, double premiumAmount, int termYears) {
            this.policyId = policyId;
            this.premiumAmount = premiumAmount;
            this.termYears = termYears;
        }
    }
}
