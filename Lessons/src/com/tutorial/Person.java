package com.tutorial;

public class Person {
    int height;
    float weight;

    public static  int  summ = 4125;

    public static void write (String str) {
        System.out.println(str);
    }

    void say (String str) {
        System.out.println(str);
    }

    //public опционально
    Person (int height, float weight) {
        this.height = height;
        this.weight = weight;
    }
    Person () {}

}
