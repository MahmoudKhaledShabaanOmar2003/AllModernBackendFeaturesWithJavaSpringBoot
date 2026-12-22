/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.lessthan100;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/FSKb2sKrGoejfJLrd
public class LessThan100{
    public static boolean checkSumOfTwoNumbers(int fristNumber , int secondNumber){
        System.out.println("The Frist Number Is = "+fristNumber);
        System.out.println("The Second Number Is = "+secondNumber);
        int sumOfNumbers = fristNumber + secondNumber;
        System.out.println("The Sum Of The Two Numbers Is = "+sumOfNumbers);
        System.out.print("Check If The Sum Of The Two Numbers Is Less Than 100: ");
        if(sumOfNumbers < 100){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean result = checkSumOfTwoNumbers(22 , 15);
        System.out.println(result);
    }
}