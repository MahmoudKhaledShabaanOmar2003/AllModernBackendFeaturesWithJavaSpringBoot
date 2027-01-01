/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.buggycode;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/fY3bzat74jGhLMepS
public class BuggyCode{
    public static String greetingName(String userName){
        System.out.println("The User Name Is : "+userName);
        String helloName = "Hello, " + userName + "!";
        System.out.print("The Greeting Name Is: ");
        return helloName;
    }
    public static void main(String[] args){
        String result = greetingName("Matt");
        System.out.println(result);
    }
}