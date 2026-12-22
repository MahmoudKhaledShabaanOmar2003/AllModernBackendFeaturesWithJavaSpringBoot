/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.willthenextfilefits;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/ccv2_f6b7938b958a87bec0c99721
public class WillTheNextFileFits{
    public static boolean checkFileFits(int fileCapacity , int fileSize , int fileUsed){
        System.out.println("The File Capacity Is = "+fileCapacity);
        System.out.println("The File Size Is = "+fileSize);
        System.out.println("The File Used Is = "+fileUsed);
        int totalSizeUsed = fileSize + fileUsed;
        System.out.print("Check The Next File Fit: ");
        if(fileCapacity >= totalSizeUsed){
           return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean checkFitting = checkFileFits(100 , 70 , 31);
        System.out.println(checkFitting);
    }
}