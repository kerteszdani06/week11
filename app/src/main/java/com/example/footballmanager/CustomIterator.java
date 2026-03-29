package com.example.footballmanager;
/**
 * CustomIterator defines a simple way to traverse a collection
 * of items sequentially without exposing the underlying structure.
 */
public interface CustomIterator<T> {
    boolean hasNext();

    T next();
}
