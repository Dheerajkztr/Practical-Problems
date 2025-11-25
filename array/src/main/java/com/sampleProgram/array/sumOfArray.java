package com.sampleProgram.array;

public class sumOfArray {
    public static void main(String[] args){
        int[] array = {1,2,3,4,5,6};
        int sum=0;
        for(int i :array){
            sum=sum+i;
            System.out.println("sum :" +sum);
        }
    }
}
