/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.convertinchestofeet;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/L53ZXmSb32TCSkciE
public class ConvertInchesToFeet{
    public static int inchesToFeets(int totalInches){
        System.out.println("The Total Inches Is = "+totalInches);
        int totalFeets = totalInches / 12;
        if(totalInches >= 12){
            System.out.print("The Total Fits Is = ");
            return totalFeets;
        }
        else{
            System.out.println("There Is No Total Feets , Because The Total Inches Is = "+totalInches);
            return 0;
        }
    }
    public static void main(String[] args){
        int totalFeets = inchesToFeets(324);
        System.out.print(totalFeets);
    }
}