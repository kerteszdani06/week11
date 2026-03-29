package com.example.footballmanager;

import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

/**
 * Generic repository class to store entities.
 * Supports adding, retrieving, and filtering using lambdas.
 * @param <T> Type of entity that extends SoccerEntity
 */
public class Repository<T extends SoccerEntity>{
    protected List<T> items = new ArrayList<>();
    //Add item to repository
    public void add(T item) {
        if (item == null)
            throw new IllegalArgumentException("Item cannot be null");
        items.add(item);
    }
    //Get all items
    public List<T> getAll(){
        return new ArrayList<>(items);
    }
    //Filter lambda items using Lambda predicate
    public List<T> filter(Predicate<T> predicate) {
        return items.stream().filter(predicate).collect(Collectors.toList());
    }
}
