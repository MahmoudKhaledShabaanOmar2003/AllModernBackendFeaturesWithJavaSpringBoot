/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.flipthebooleanvalue;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/KWRQP86jxzM9SZmRM
public class FlipTheBooleanValue{
    public static boolean reversingBooleanValue(boolean booleanValue){
        System.out.println("The Boolean Value Is: "+booleanValue);
        boolean reversingBoolVal = !booleanValue;
        System.out.print("The Reversing Boolean Value Is: ");
        return reversingBoolVal;
    }
    public static void main(String[] args){
        boolean reversingValue = reversingBooleanValue(true);
        System.out.println(reversingValue);
    }
}