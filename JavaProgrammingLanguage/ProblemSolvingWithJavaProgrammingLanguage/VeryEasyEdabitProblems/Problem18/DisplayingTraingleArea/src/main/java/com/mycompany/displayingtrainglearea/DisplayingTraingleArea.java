/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.displayingtrainglearea;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/B4HjZbBh9yuELmjna
public class DisplayingTraingleArea{
    public static int returnTraingleArea(int traingleHeight , int traingleBase){
        System.out.println("The Traingle Height Is = "+traingleHeight);
        System.out.println("The Traingle Base Is = "+traingleBase);
        int traingleArea = (traingleHeight * traingleBase) / 2;
        System.out.print("The Traingle Area Is = ");
        return traingleArea;
    }
    public static void main(String[] args){
        int displayingArea = returnTraingleArea(10 , 20);
        System.out.print(displayingArea);
    }
}