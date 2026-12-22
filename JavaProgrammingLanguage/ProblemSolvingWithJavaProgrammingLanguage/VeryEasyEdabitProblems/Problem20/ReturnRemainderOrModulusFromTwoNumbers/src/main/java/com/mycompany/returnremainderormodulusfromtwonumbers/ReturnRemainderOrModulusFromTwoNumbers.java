/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.returnremainderormodulusfromtwonumbers;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/RNMKdSEhxdxf2fWsa
public class ReturnRemainderOrModulusFromTwoNumbers{
    public static int returnRemainderBetweenTwoNumbers(int fristNumber , int secondNumber){
        System.out.println("The Frist Number Is = "+fristNumber);
        System.out.println("The Second Number Is = "+secondNumber);
        int remainderOfTwoNumbers = fristNumber % secondNumber;
        System.out.print("The Remainder Between The Two Numbers Is = ");
        return remainderOfTwoNumbers;
    }
    public static void main(String[] args){
        int displayingRemainderOfNums = returnRemainderBetweenTwoNumbers(1 , 3);
        System.out.print(displayingRemainderOfNums);
        
    }
}