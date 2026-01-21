package org.interview.questions;

public class FibonacciSeries {
    //0, 1, 1, 2, 3, 5, 8, 13, 21
    public static void main(String[] args) {

        int n = 9;
        int first = 0;
        int second = 1;

        System.out.println(first);
        System.out.println(second);

        for (int i = 2; i < n; i++) {
            int next = first + second;
            System.out.println(next);
            first = second;
            second = next;
        }

    }
}
