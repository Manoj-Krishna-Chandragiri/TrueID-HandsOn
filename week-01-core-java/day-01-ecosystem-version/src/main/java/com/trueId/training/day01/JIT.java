package com.trueId.training.day01;

public class JIT {
    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        long sum=0;
        for (int i=0; i<2_000_000_000; i++) {
//            sum+=i;
        }
        long endTime = System.currentTimeMillis();
        System.out.println("Time taken: "+(endTime-startTime)+" ms");
        System.out.println("Sum: "+sum);
    }
}