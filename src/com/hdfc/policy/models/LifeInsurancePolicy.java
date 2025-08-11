package com.hdfc.policy.models;

// LifeInsurancePolicy
public class LifeInsurancePolicy extends Policy implements Renewable {
    public LifeInsurancePolicy(String policyId, double premiumAmount, int termYears) {
        super(policyId, premiumAmount, termYears);
    }

    // Example formula: maturity = premium * term * 1.5
    @Override
    public double calculateMaturityAmount() {
        return getPremiumAmount() * getTermYears() * 1.5;
    }
}

