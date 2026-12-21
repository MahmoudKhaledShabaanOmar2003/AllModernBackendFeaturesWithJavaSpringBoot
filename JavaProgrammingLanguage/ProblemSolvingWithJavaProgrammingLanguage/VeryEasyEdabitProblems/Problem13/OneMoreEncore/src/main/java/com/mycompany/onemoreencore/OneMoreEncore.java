/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.onemoreencore;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/ccv2_e3189c6be52304e622935181
public class OneMoreEncore{
    public static int calcTotalEncore(int totalSongs){
        System.out.println("The Total Songs Is = "+totalSongs);
//        int totalEncor = totalSongs + 1;
          int totalEncor = ++totalSongs;
        System.out.print("The Total Encore Is = ");
        return totalEncor;
    }
    public static void main(String[] args){
        int result = calcTotalEncore(8);
        System.out.print(result);
    }
}