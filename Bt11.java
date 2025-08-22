package org.example;

import java.util.Random;

public class Bt12 {
    public static void main(String[] args) {
        Random rand = new Random();
        int sl = 0;
        while(true){
            int r1 = rand.nextInt(5) + 1;
            int r2 = rand.nextInt(5) + 1;
            if (r1 == r2 ) {
                sl++;
                System.out.println(r1 + " " + r2);
                break;
            }
            else {
                System.out.println(r1 + " " + r2);
                sl++;
            }
        }
        System.out.println("So lan: " + sl);
    }
}
