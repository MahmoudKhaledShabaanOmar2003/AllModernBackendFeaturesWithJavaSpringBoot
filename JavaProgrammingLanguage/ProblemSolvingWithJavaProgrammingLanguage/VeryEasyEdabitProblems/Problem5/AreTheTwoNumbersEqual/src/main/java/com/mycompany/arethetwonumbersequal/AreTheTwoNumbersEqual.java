/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arethetwonumbersequal;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/5gpukjfi5rAH8MvKF
public class AreTheTwoNumbersEqual{
    public static boolean checkEquality(int fristNumber , int secondNumber){
        System.out.println("The Frist Number Is = "+fristNumber);
        System.out.println("The Second Number Is = "+secondNumber);
        System.out.print("Check The Two Equality Is :");
        if(fristNumber == secondNumber){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean equality = checkEquality(10 , 10);
        System.out.print(equality);
    }
}