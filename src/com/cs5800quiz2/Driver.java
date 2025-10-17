package com.cs5800quiz2;

import java.util.ArrayList;
import java.util.Arrays;

public class Driver {
    public static void main(String[] args) {
        System.out.println("---Shallow Copy Example---");
        BookShallowCopy book1 = new BookShallowCopy("Shallow", "John Doe",  new ArrayList<>(Arrays.asList("1", "2", "3")));
        BookShallowCopy book2 = book1.clone();
        System.out.println("Book1: " + book1);
        System.out.println("Book2: " + book2);
        System.out.println("*Add new chapter*");
        book1.getChapters().add("A new chapter for Book1");
        System.out.println("Book1: " + book1);
        System.out.println("Book2: " + book2);

        System.out.println();
        System.out.println("---Deep Copy Example---");
        BookDeepCopy book3 = new BookDeepCopy("Deep", "John Doe", new ArrayList<>(Arrays.asList("1", "2", "3")));
        BookDeepCopy book4 = book3.clone();
        System.out.println("Book3: " + book3);
        System.out.println("Book4: " + book4);
        System.out.println("*Add new chapter*");
        book3.getChapters().add("A new chapter for Book3");
        System.out.println("Book3: " + book3);
        System.out.println("Book4: " + book4);
    }
}
