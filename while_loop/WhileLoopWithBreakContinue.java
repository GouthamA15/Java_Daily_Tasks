package com.Java_Daily_Tasks.while_loop;


public class WhileLoopWithBreakContinue {

    //Q1: Print numbers from 1 to 20. Stop printing when the number reaches 10.
    public static void print1to20() {
        System.out.println("Print numbers from 1 to 20. Stop printing when the number reaches 10: ");
        int i = 1;
        while (i <= 20) {
            System.out.println(i);
            if(i == 10)
                break;
            i++;
        }
    }

    //Q2: Print numbers from 50 to 1. Stop when the number reaches 35.
    public static void print50to1() {
        System.out.println(" Print numbers from 50 to 1. Stop when the number reaches 35: ");
        int i = 50;
        while (i >= 1) {
            System.out.println(i);
            if(i == 35)
                break;

            i--;

        }
    }

    //Q3: Print multiples of 3 from 1 to 100. Stop when the value reaches 30.
    public static void printMultipleOf3() {
        System.out.println("Print multiples of 3 from 1 to 100. Stop when the value reaches 30: ");
        int i = 1;
        int n = 3;

        while (i <= 100) {
            System.out.println(n * i);
            if(n * i == 30)
                break;

            i++;
        }
    }

    //Q4: Print even numbers from 1 to 50. Stop after printing 20.
    public static void print1to50even() {
        System.out.println("Print even numbers from 1 to 50. Stop after printing 20: ");
        int i = 1;
        while(i <= 50) {
            if(i % 2 == 0)
                System.out.println(i);

            if(i == 20)
                break;
            i++;
        }
    }

    //Q5: Print the multiplication table of 7. Stop when the result becomes greater than 35.
    public static void printMultiplicationTableOf7() {
        System.out.println(" Print the multiplication table of 7. Stop when the result becomes greater than 35: ");
        int i = 1;
        int n = 7;

        while(i <= 10) {
            System.out.println(n+ " * "+i+" = "+n * i);

            if(n * i > 35)
                break;

            i++;
        }
    }

    //Q6: Print numbers from 1 to 20, skipping 5.
    public static void print1to20skip5() {
        System.out.println("Print numbers from 1 to 20, skipping 5: ");
        int i = 1;
        while(i <= 20) {
            if(i == 5) {
                i++;
                continue;
            }

            System.out.println(i);
            i++;
        }
    }

    //Q7: Print numbers from 1 to 50, skipping multiples of 5.
    public static void print1to50skipMultiplesOf5() {
        System.out.println("Print numbers from 1 to 50, skipping multiples of 5: ");
        int i = 1;

        while(i <= 50) {
            if(i % 5 == 0) {
                i++;
                continue;
            }

            System.out.println(i);
            i++;
        }
    }

    //Q8: Print odd numbers from 1 to 100 using continue.
    public static void print1to100oddUsingContinue() {
        System.out.println("Print odd numbers from 1 to 100 using continue: ");
        int i = 1;
        while(i <= 100) {
            if(i % 2 == 0) {
                i++;
                continue;
            }

            System.out.println(i);
            i++;
        }
    }

    //Q9: Print even numbers from 1 to 100 using continue.0
    public static void print1to100EvenUsingContinue() {
        System.out.println("Print even numbers from 1 to 100 using continue: ");
        int i = 1;
        while(i <= 100) {
            if (i % 2 == 1) {
                i++;
                continue;
            }

            System.out.println(i);
            i++;
        }
    }

    //Q10: Print numbers from 1 to 30, skipping numbers divisible by 3.
    public static void print1to30SkippingDivisibleBy3() {
        System.out.println("Print numbers from 1 to 30, skipping numbers divisible by 3: ");
        int i = 1;
        while(i <= 30) {
            if(i % 3 == 0) {
                i++;
                continue;
            }

            System.out.println(i);
            i++;
        }
    }

    static void main() {
        print1to20();
        System.out.println("============================");
        print50to1();
        System.out.println("============================");
        printMultipleOf3();
        System.out.println("============================");
        print1to50even();
        System.out.println("============================");
        printMultiplicationTableOf7();
        System.out.println("============================");
        print1to20skip5();
        System.out.println("============================");
        print1to50skipMultiplesOf5();
        System.out.println("============================");
        print1to100oddUsingContinue();
        System.out.println("============================");
        print1to100EvenUsingContinue();
        System.out.println("============================");
        print1to30SkippingDivisibleBy3();
    }
}
