/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.basicvariableassignment;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/Phy3ESenwRH6KNytm
public class BasicVariableAssignment{
    public static String namingString(String name){
        String b = "Edabit";
        System.out.println("The User Name Is : "+name);
        String namingStr = name + b;
        System.out.println("The String Naming Is : ");
        return namingStr;
    }
    public static void main(String[] args){
        String result = namingString("Mubashir");
        System.out.println(result);
    }
}