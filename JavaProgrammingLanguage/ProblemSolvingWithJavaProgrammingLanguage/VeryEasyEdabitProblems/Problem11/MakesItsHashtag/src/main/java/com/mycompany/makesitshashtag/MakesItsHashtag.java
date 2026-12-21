/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.makesitshashtag;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/ccv2_de9a82a092eadb1a5b178df4
public class MakesItsHashtag{
    public static String hashTagCreator(String strText){
        System.out.println("The String Text Is :"+strText);
        String hashTagText = "#" + strText;
        System.out.print("The HashTag Text Is: ");
        return hashTagText;
    }
    public static void main(String[] args){
        String hashTag = hashTagCreator("coding");
        System.out.print(hashTag);
                
    }
}