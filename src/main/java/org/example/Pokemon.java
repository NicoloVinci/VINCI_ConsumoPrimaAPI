package org.example;

public record Pokemon(int id, String name, String type1, String type2) {

    @Override
    public String toString() {
        if (type2 == null) {
            return "Pokemon con id " + id + ", nome " + name + ", tipo1 " + type1;
        }
        return "Pokemon con id " + id + ", nome " + name + ", tipo1 " + type1 + ", tipo2 " + type2;
    }
}
