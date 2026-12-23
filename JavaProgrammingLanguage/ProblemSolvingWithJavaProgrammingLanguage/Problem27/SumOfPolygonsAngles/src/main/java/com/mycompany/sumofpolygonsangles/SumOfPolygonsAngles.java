/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sumofpolygonsangles;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/ZdHBAkK9qfFCNKfPQ
public class SumOfPolygonsAngles{
    public static int totalPolygonsAngles(int totalAngles){
        System.out.println("The Total Angles Is = "+totalAngles);
        int SumOfPolygonAngles = (totalAngles - 2) * 180;
        System.out.print("The Total Polygons Angles Is = ");
        return SumOfPolygonAngles;
    }
    public static void main(String[] args){
        int totalPolygons = totalPolygonsAngles(6);
        System.out.print(totalPolygons);
    }
}