/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.isthenumberislessthanorequaltozero;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/EP66YmuNMWhRZdniY
public class IsTheNumberIsLessThanOrEqualToZero{
    public static boolean checkNumber(int number){
        System.out.println("The Number Is = "+number);
        System.out.print("Check If The Number Is Less Than , Or Equal To Zero: ");
        if(number <= 0){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean checkNum = checkNumber(10);
        System.out.print(checkNum);
    }
}