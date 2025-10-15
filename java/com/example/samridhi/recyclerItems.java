package com.example.samridhi;
public class recyclerItems {
    private String name;
    private int age;
    private int imageResId;

    public recyclerItems(String name, int age, int imageResId) {
        this.name = name;
        this.age = age;
        this.imageResId = imageResId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int getImageResId() {
        return imageResId;
    }
}
