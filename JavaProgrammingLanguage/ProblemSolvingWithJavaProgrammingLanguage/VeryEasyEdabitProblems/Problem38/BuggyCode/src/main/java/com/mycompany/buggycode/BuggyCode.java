/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.buggycode;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/ccv2_5a1333cc9378bb3fe35046fb
public class BuggyCode{
    public static int returnCubeOfNumber(int number){
        System.out.println("The Number Is = "+number);
        int cubeOfNumber = number * number * number;
        System.out.print("The Cube Of The Number Is = ");
        return cubeOfNumber;
    }
    public static void main(String[] args){
        int cube = returnCubeOfNumber(3);
        System.out.print(cube);
    }
}