/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.returnsumofthetwonumbers;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/8Ty2vq2YtcBp6CFc8
public class ReturnSumOfTheTwoNumbers{
    public static int calcSumOfTwoNums(int fristNumber , int secondNumber){
        System.out.println("The Frist Number Is = "+fristNumber);
        System.out.println("The Second Number Is = "+secondNumber);
        int sumOfNums = fristNumber + secondNumber;
        System.out.print("The Sum Of The Two Numbers Is = ");
        return sumOfNums;
    }
    public static void main(String[] args){
        int result = calcSumOfTwoNums(3 , 2);
        System.out.print(result);
    }
}