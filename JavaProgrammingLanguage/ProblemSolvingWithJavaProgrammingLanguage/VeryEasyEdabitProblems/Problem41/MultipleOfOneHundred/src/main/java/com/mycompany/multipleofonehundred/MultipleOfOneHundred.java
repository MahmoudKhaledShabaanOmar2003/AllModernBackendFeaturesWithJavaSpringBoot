/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.multipleofonehundred;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/KnRj8TSD63JBpzDfi
public class MultipleOfOneHundred{
    public static boolean ckeckDivisibility(int number){
        System.out.println("The Number Is = "+number);
        int isDivisibleByOneHundred = number % 100;
        System.out.print("The Number If Multiplying By One Hundred Is: ");
        if(isDivisibleByOneHundred == 0){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean isMultiplyingByOneHundred = ckeckDivisibility(1000);
        System.out.print(isMultiplyingByOneHundred);
        
    }
}