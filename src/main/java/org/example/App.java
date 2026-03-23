package org.example;

import static java.lang.Long.sum;

public class App {
    public static void main(String[] args){
        System.out.println("Hello,Maven");
        System.out.println("This is the simple realworld example...");

        int a=5;
        int b=10;
        System.out.println("sum of "+ a + " and " + b + " is " +sum(a,b));
    }
    public static int num(int x,int y){
        return x + y;
    }
}
