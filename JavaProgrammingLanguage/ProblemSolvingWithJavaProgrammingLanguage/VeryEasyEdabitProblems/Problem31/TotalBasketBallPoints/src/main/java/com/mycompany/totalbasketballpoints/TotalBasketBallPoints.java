/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.totalbasketballpoints;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/3MqevrgExMbgmBrLG
public class TotalBasketBallPoints{
    public static int totalPoints(int twos , int threes){
        System.out.println("The Two Pointers Is = "+twos);
        System.out.println("The Three Pointers Is = "+threes);
        int points = twos * 2 + threes * 3;
        System.out.print("The Total Basket Ball Points Is = ");
        return points;
    }
    public static void main(String[] args){
        int result = totalPoints(13 , 12);
        System.out.print(result);
    }
}