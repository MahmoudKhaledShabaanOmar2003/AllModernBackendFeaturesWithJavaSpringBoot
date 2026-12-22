/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arethenumbersequal;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/gdRGePvnZDfQGDS8g
public class AreTheNumbersEqual{
    public static boolean checkEquality(int fristNumber , int secondNumber){
        System.out.println("The Frist Number Is = "+fristNumber);
        System.out.println("The Second Number Is = "+secondNumber);
        System.out.print("Are The Two Numbers Equal: ");
        if(fristNumber == secondNumber){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean equality = checkEquality(1 , 1);
        System.out.println(equality);
    }
}