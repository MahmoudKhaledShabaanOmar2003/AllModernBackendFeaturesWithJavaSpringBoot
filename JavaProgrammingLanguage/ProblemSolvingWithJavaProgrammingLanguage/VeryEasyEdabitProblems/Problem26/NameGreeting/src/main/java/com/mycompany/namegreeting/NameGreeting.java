/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.namegreeting;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/JAtN6KLtahAkmT3n3
public class NameGreeting{
    public static String helloName(String userName){
        System.out.println("The User Name Is: "+userName);
        String greeting = "Hello " + userName + "!";
        System.out.print("The Greeting Name Is:");
        return greeting;
    }
    public static void main(String[] args){
        String result = helloName("Gerald");
        System.out.print(result);
    }
}