/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.openyourlootbag;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/ccv2_4a994b0e1fe6968796254eb1
import java.util.Arrays;
public class OpenYourLootBag{
    public static String returnFristLoot(String[] lootBags){
        System.out.println("The Array Of The Loot Bags Is: "+Arrays.toString(lootBags));
        String fristLoot = lootBags[0];
        System.out.print("The Frist Loot From The Loot Bags Is: ");
        return fristLoot;
    }
    public static void main(String[] args){
        String result = returnFristLoot(new String[]{"Potion" , "Gold" , "Ruby"});
        System.out.print(result);
    }
}