/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.thefarmproblem;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/eKRNd9YqFNAXKuGxd
public class TheFarmProblem{
    public static int totalAnimalsLegs(int numsOfChickens , int numsOfCows , int numsOfPigs){
        System.out.println("The Number Of Chickens Is = "+numsOfChickens);
        System.out.println("The Number Of Cows Is = "+numsOfCows);
        System.out.println("The Number Of Pigs Is = "+numsOfPigs);
        int totalLegs = 2 * numsOfChickens + 4 * numsOfCows + 4 * numsOfPigs;
        System.out.print("The Total Numbers Of Animals Legs (Chickens , Cows , And Finally Pigs) Is = ");
        return totalLegs;
    }
    public static void main(String[] args){
        int legs = totalAnimalsLegs(2 , 3 , 5);
        System.out.println(legs);
    }
}