/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.checkifintegernumberdivisiblebyfive;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/XjYMguBCEf7WqEu8M
public class CheckIfIntegerNumberDivisibleByFive{
    public static boolean checkDivisiblity(int number){
        System.out.println("The Integer Number Is = "+number);
        System.out.print("Number Is Divisible By The Five: ");
        if(number %5 == 0){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
       boolean check = checkDivisiblity(-55);
       System.out.print(check);
    }
}