package main.prac_20.number_3;

import java.io.Serializable;

public class Example<T extends Comparable<T>,
        V extends Animal & Serializable,
        K> {

    private T value;
    private V animal;
    private K other;

    public Example(T value, V animal, K other) {
        this.value = value;
        this.animal = animal;
        this.other = other;
    }

    public T getValue() {
        return value;
    }

    public V getAnimal() {
        return animal;
    }

    public K getOther() {
        return other;
    }
}

