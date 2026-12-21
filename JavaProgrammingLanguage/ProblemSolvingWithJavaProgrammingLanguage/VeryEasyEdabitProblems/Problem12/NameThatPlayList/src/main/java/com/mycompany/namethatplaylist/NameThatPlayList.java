/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.namethatplaylist;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/ccv2_cd68bfdcfa174dbeb6e3cd5a
public class NameThatPlayList{
    public static String namingPlayListCreator(String name){
        System.out.println("The Name Is: "+name);
        
        if(((name.length() > 0) && (name.length() <= 30)) && (!name.startsWith(" ")) && (!name.endsWith(" "))){
            String namingPlayList = name+" Mix";
            System.out.print("The Naming PlayList Is :");
            return namingPlayList;
        }
        else{
            return "Please Check Your Entered Name";
        }
    }
    public static void main(String[] args){
        String result = namingPlayListCreator("Rainy");
        System.out.print(result);
    }
}