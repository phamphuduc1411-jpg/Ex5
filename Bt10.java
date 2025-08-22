package org.example;

import java.util.Scanner;

public class Bt11 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int z = 2*n-1;
        int mid = n;
        for (int i=1 ; i <= n ; i++){
            for (int j=1 ; j <= z ; j++){
                if (i == n){
                    System.out.print("*");
                }
                else {
                    int l = mid - (i-1);
                    int r = mid + (i-1);
                    if (j == l || j == r) System.out.print("*");
                    else System.out.print(" ");
                }
            }
            System.out.println("");
        }
    }
}
