/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.arcabeinitials;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge
public class ArcabeInitials{
    public static String ConvertAllToUpper(String initialsText){
        System.out.println("The Initial Text Is: "+initialsText);
        String upperCaseText = initialsText.toUpperCase();
        System.out.print("The Upper Case Text Is: ");
        return upperCaseText;
    }
    public static void main(String[] args){
        String upper = ConvertAllToUpper("abc");
        System.out.print(upper);
    }
}