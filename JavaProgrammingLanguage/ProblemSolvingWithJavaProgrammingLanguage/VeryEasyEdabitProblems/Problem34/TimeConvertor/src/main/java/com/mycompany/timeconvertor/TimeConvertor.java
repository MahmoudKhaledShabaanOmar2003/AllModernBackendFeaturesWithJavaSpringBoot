/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.timeconvertor;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/78n7cFZqNLMzE2DKZ
public class TimeConvertor{
    public static int convertHoursAndMinutesIntoSeconds(int totalHours , int totalMinutes){
        System.out.println("The Total Hours Is = "+totalHours);
        System.out.println("The Total Minutes Is = "+totalMinutes);
        int totalSecondsFromHours = totalHours * 60 * 60;
        int totalSecondsFromMinutes = totalMinutes * 60;
        System.out.print("The Total Seconds From Hours Is = "+totalSecondsFromHours+" \nAnd The Total Seconds From The Minutes Is = "+totalSecondsFromMinutes);
        int totalSeconds = totalSecondsFromHours + totalSecondsFromMinutes;
        System.out.print("\nThe Total Seconds From Hours , And Minutes Is = ");
        return totalSeconds;
//        return totalSecondsFromMinutes;
    }
    public static void main(String[] args){
        int result = convertHoursAndMinutesIntoSeconds(1 , 3);
        System.out.print(result);
    }
}