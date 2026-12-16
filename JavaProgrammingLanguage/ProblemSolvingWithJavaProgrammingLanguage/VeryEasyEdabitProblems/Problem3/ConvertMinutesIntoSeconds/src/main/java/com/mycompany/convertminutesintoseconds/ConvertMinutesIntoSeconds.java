/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.convertminutesintoseconds;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/2t8JDxF7wLrg7yJ5E
public class ConvertMinutesIntoSeconds{
    public static int calcTotalSeconds(int totalMinutes){
        System.out.println("The Total Minutes Is = "+totalMinutes);
        int totalSeconds = totalMinutes * 60;
        System.out.print("The Total Seconds Is = ");
        return totalSeconds;
    }
    public static void main(String[] args){
        int calcSecs = calcTotalSeconds(5);
        System.out.print(calcSecs);
    }
}