/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.playertwohasjoined;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/ccv2_2dcf7fb10f2674a6601f4c16
public class PlayerTwoHasJoined{
    public static boolean checkTwoPlayersJoined(String userName){
        System.out.println("The User Name Is :"+userName);
        System.out.print("The Two User Is Joined Is: ");
        if(((userName.length() > 0) && (userName.length() <= 20)) && (userName.matches("[a-zA-Z0-9_]+"))){
            return true;
        }
        else{
            return false;
        }
    }
    public static void main(String[] args){
        boolean result = checkTwoPlayersJoined("Mahmoud090_");
        System.out.print(result);
    }
}