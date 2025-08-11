package com.hdfc.policy.repository;

import java.util.*;

public class Repository<T> {
    private final Map<String, T> store = new HashMap<>();

    public void add(String id, T obj) {
        store.put(id, obj);
    }

    public Optional<T> get(String id) {
        return Optional.ofNullable(store.get(id));
    }

    public void remove(String id) {
        store.remove(id);
    }

    public List<T> listAll() {
        return new ArrayList<>(store.values());
    }

    public Map<String, T> getMap() {
        return Collections.unmodifiableMap(store);
    }
}
