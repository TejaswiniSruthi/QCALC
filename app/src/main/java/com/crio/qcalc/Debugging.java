package com.crio.qcalc;

public class Debugging {
    public static void main(String[] args){
        int num1 = 9;
        int num2 = 10;
        int result = sum(num1,num2);
        System.out.println(result);
        printData();
    }

    private static int sum(int a, int b){
        int res = a+b;
        return res;
    }

    private static void printData(){
        System.out.println("This is debugging");
        System.out.println("Debugging is fun!");
    }
}
