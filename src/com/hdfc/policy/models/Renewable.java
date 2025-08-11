package com.hdfc.policy.models;

import java.util.Map;
import java.util.Objects;

    public interface Renewable {
        default boolean canRenew() {
            return true;
        }
        static void printRenewablePolicy() {
            System.out.println("This is a renewable policy");
        }
    }
