/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.fixtheexpression;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/BeW6HMLCfGzHxkzbe
public class FixTheExpression{
    public static boolean checkIsSeven(int number){
        System.out.println("The Number Is = "+number);
        System.out.print("Check Is Seven: ");
        if(number == 7){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean isSeven = checkIsSeven(7);
        System.out.println(isSeven);
    }
}