/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.returnsomethingtome;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/ZuoKAgmH8G2vHtLzi
public class ReturnSomeThingToMe{
    public static String displayingSomeThing(String something){
        System.out.println("The Something Text Is: "+something);
        String displayingSomethingToMe = "Something " + something;
        return displayingSomethingToMe;
    }
    public static void main(String[] args){
        String result = displayingSomeThing("Is Better Than No Thing...");
        System.out.println(result);
    }
}