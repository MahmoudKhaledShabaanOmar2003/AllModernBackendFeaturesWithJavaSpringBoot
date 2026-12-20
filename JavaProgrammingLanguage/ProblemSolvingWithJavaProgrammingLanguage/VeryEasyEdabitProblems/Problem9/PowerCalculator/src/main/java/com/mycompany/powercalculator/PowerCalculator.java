/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.powercalculator;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/6MTtawFBLqDRSqiSf
public class PowerCalculator{
    public static int calcPower(int voltage , int current){
        System.out.println("The Voltage Is = "+voltage);
        System.out.println("The Current Is = "+current);
        int power = voltage * current;
        System.out.print("The Power Is = ");
        return power;
    }
    public static void main(String[] args){
        int result = calcPower(10 , 230);
        System.out.println(result);
    }
}