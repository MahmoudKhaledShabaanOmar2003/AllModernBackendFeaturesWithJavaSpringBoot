/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.usingandoperator;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/NhwrwfjHZ9Dpz2J5K
public class UsingAndOperator{
    public static boolean checkAndOperator(boolean fristBool , boolean secondBool){
        System.out.println("The Frist Boolean Is: "+fristBool);
        System.out.println("The Second Boolean Is: "+secondBool);
        if(fristBool == true && secondBool == true){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean result = checkAndOperator(true , false);
        System.out.print(result);
    }
}