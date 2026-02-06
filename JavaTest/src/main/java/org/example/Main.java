package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println(getAgeCategory(5));
        System.out.println(getAgeCategory(25));
        System.out.println(getAgeCategory(70));
    }

    public static String getAgeCategory(int age) {
        if (age < 0) {
            return "некорректный возраст";
        }else if (age <= 12) {
            return "ребенок";
        }else if (age <= 64) {
            return "взрослый";
        }else {
            return "дедус";
        }
    }
}