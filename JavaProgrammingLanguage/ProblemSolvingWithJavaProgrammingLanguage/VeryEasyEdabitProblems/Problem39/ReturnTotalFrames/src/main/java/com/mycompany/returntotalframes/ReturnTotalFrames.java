/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.returntotalframes;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/pwDhjNEqDFWGzELLS
public class ReturnTotalFrames{
    public static int totalFramesPerSeconds(int totalMinutes , int totalFramesPerSeconds){
        System.out.println("The Total Minutes Is = "+totalMinutes);
        System.out.println("The Total Frames Per Seconds Is = "+totalFramesPerSeconds);
        int totalFPS = totalMinutes * totalFramesPerSeconds * 60;
        System.out.print("The Total Frames Per Seconds Is = ");
        return totalFPS;
    }
    public static void main(String[] args){
        int result = totalFramesPerSeconds(10 , 1);
        System.out.println(result);
    }
}