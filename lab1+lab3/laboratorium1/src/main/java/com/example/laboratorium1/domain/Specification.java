package com.example.laboratorium1.domain;

public interface Specification<T> {

    void isSatisfiedBy(T candidate);
}