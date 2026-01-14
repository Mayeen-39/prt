package org.example;

public class HelloWorld {

    public static void main(String[] args) {
        methodA();
        methodB();
    }


    static void methodA() {
        System.out.println("Hello from branchA!");
        System.out.println("Szia vilag!");
    }


    static void methodB() {
        System.out.println("Bye from branchB!");
    }
}

