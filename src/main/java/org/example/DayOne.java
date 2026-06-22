package org.example;

public class DayOne {
    // Week One - Java Foundations
    int userInputNum;
    String userInputString;

    public DayOne(int userInputNum) {
        this.userInputNum = userInputNum;
    }
    public DayOne(String userInputString) {
        this.userInputString =userInputString;
    }

    // fizzbuzz
    public void Fizzbuzz() {
        for (int i = 1; i <= userInputNum; i++) {
            if (i % 3 == 0 && i % 5 == 0) {
                System.out.println("FIZZBUZZ");
            } else if (i % 3 == 0) {
                System.out.println("FIZZ");
            } else if (i % 5 == 0) {
                System.out.println("BUZZ");
            } else {
                System.out.println(i);
            }
        }
    }
//    Prime Numbers
    public void PrimeNum() {
        boolean isPrime = true;

        if (userInputNum <= 0) {
            isPrime = false;
        } else {
            for (int i = 2; i < userInputNum; i++) {
                if (userInputNum % i == 0) {
                    isPrime = false;
                    break;
                }
            }
        }
        String result = isPrime ? userInputNum + " is a prime number." : userInputNum + " is not a prime number.";
        System.out.println(result);
    }
//    Reverse string
    public  void ReverseString() {
        StringBuilder emptyString = new StringBuilder();
        for (int i = 0; i < userInputString.length(); i++) {
            emptyString.insert(0, userInputString.charAt(i));
        }
        System.out.println(emptyString);
    }
//    Palindrome checker
    public  void Palindrome() {
        StringBuilder emptyString = new StringBuilder();
        for (int i = 0; i < userInputString.length(); i++) {
            emptyString.insert(0, userInputString.charAt(i));
        }

        if (emptyString.toString().equals(userInputString)) {
            System.out.println(userInputString + " is a palindrome");
        } else {
            System.out.println(userInputString + " is not a palindrome");
        }
    }
}
