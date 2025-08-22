package org.example;

import java.util.Map;
import java.util.Scanner;

public class Bt13 {
    public static boolean snt(int n){
        if (n < 2) return false;
        for (int i=2 ; i <= Math.sqrt(n) ; i++){
            if (n % i == 0) return false;
        }
        return true;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        if (snt(n)) System.out.println(n + " là số nguyên tố");
        else System.out.println(n + " không là số nguyên tố");
    }
}
