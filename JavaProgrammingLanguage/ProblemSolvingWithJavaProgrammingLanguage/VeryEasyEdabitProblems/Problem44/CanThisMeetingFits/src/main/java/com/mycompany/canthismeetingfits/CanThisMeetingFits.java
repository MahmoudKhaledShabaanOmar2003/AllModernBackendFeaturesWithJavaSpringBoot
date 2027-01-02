/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.canthismeetingfits;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/ccv2_a5ee4c46e59c4571adec72d3
import java.util.Arrays;
public class CanThisMeetingFits{
    public static boolean checkFitting(int[] availableHours , int[] meetingHours){
        System.out.println("The Available Hours Is: "+Arrays.toString(availableHours));
        System.out.println("The Starting Of The Available Hour Is: "+availableHours[0]);
        System.out.println("The Ending Of The Available Hour Is: "+availableHours[1]);
        System.out.println("The Meeting Hours Is: "+Arrays.toString(meetingHours));
        System.out.println("The Starting Of The Meeting Hour Is: "+meetingHours[0]);
        System.out.println("The Ending Of The Meeting Hour Is: "+meetingHours[1]);
        System.out.print("Can This Meeting Fits Is: ");
       if((availableHours[0] <= meetingHours[0]) && (availableHours[1] >= meetingHours[1])){
           return true;
       }
       else{
           return false;
       }
    }
    public static void main(String[] args){
        boolean result = checkFitting(new int[] {9 , 12} , new int[] {10 , 11});
        System.out.println(result);
    }
}