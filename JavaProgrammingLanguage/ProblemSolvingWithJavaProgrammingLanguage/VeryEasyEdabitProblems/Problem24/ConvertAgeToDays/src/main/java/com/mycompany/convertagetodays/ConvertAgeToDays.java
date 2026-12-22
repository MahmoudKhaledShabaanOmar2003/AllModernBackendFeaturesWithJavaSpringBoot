/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.convertagetodays;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/eqcCH2WbEXFLDyiQi
public class ConvertAgeToDays{
    public static int returnTotalDays(int ageInYears){
        System.out.println("The Age Into Years Is = "+ageInYears);
        int ageIntoDays = ageInYears * 365;
        System.out.print("The Age Into Days Is = ");
        return ageIntoDays;
    }
    public static void main(String[] args){
        int totalDays = returnTotalDays(65);
        System.out.print(totalDays);
    }
}