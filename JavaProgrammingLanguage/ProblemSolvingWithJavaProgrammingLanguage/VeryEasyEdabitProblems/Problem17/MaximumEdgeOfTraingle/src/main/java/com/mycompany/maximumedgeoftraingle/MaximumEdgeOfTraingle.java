/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.maximumedgeoftraingle;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/zBhuXyFeSQdizC5LW
public class MaximumEdgeOfTraingle{
    public static int returnMaximumEdge(int fristTraingleSideLength , int secondTraingleSideLength){
        System.out.println("The Frist Traingle Side Length Is = "+fristTraingleSideLength);
        System.out.println("The Second Traingle Side Length Is = "+secondTraingleSideLength);
        int maximumTraingleEdge = fristTraingleSideLength + secondTraingleSideLength - 1;
        System.out.print("The Maximum Traingle Edge Is = ");
        return maximumTraingleEdge;
    }
    public static void main(String[] args){
        int maximumEdge = returnMaximumEdge(8 , 10);
        System.out.print(maximumEdge);
    }
}