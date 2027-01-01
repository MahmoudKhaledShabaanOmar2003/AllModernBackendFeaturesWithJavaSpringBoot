/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.nameyourspell;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/ccv2_2c902cdbbf0e474aab618f35
public class NameYourSpell{
    public static String namingSpell(String spell){
        System.out.println("The Spell Text Is: "+spell);
        if((spell.length() > 0) && (spell.length() <= 30) && (!spell.startsWith(" ")) && (!spell.endsWith(" "))){
            String spellingName = spell + " Of Doom...";
            System.out.println("The Spelling Name Is: ");
            return spellingName;
        }
        else{
            System.out.println("Please Enter A Valid Spell Text... , Because Your Entered Spell Text Is:");
            return spell;
        }
    }
    public static void main(String[] args){
        String result = namingSpell(" Ice Storm");
        System.out.println(result);
    }
}