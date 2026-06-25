package com.crio.qcalc;

public class StandardCalculator {

    public static void getVersion(){
        System.out.println("Standard Calculator 1.0");
        
    }
    private int result;

    public int getResult(){
        return result;
    }

    private void setResult(int result){
        this.result = result;
    }

    public void clearResult() {
        result = 0;
    }

    public int add(int num1, int num2){
        int sum =  num1+num2;
        setResult(sum);
        return sum;
    }


    public int subtract(int num1, int num2){
        int difference = num2-num1;
        setResult(difference);
        return difference;
    }


    public int multiply(int num1, int num2){
        int product = num1*num2;
        setResult(product);
        return product;
    }


    public int divide(int num1, int num2){
        int quotient = num1/num2;
        setResult(quotient);
        return quotient;
    }

    




}
