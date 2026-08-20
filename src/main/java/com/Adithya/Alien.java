package com.Adithya;

import java.beans.ConstructorProperties;

public class Alien {

    private int age;
    private Laptop lap;

    public Alien(){
        System.out.println("object creation");
    }

    @ConstructorProperties({"age", "lap"})
    public Alien(int age, Laptop lap){
        System.out.println("para constructor called");
        this.age = age;
        this.lap = lap;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Laptop getLap() {
        return lap;
    }

    public void setLap(Laptop lap) {
        this.lap = lap;
    }

    public void code(){
        System.out.println("Alien calling");
        lap.compile();
    }
}
