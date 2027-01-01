/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.togglednd;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/ccv2_054f76c663b3fdfe703667f1
public class ToggleDND{
    public static boolean returnOppositeOfEnabled(boolean isEnabled){
        System.out.println("Is Enabled Is: "+isEnabled);
        boolean reversingOfEnabled = !isEnabled;
        System.out.print("The Opposite Of The Enabled Is: ");
        return reversingOfEnabled;
    }
    public static void main(String[] args){
        boolean oppositeOfEnabled = returnOppositeOfEnabled(true);
        System.out.println(oppositeOfEnabled);
    }
}