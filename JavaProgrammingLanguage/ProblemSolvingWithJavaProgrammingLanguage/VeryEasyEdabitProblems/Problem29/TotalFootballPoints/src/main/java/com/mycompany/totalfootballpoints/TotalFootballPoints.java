/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.totalfootballpoints;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/wWsD84bEGZgWp6NN5
public class TotalFootballPoints{
    public static int calcTotalPoints(int totalWins , int totalDraws , int totalLosses){
        System.out.println("The Total Wins Is = "+totalWins);
        System.out.println("The Total Draws Is = "+totalDraws);
        System.out.println("The Total Losses Is = "+totalLosses);
        int totalPoints = totalWins * 3 + totalDraws * 1 + totalLosses * 0;
        System.out.print("The Total Points Is = ");
        return totalPoints;
    }
    public static void main(String[] args){
        int points = calcTotalPoints(3 , 4 , 2);
        System.out.print(points);
    }
}