/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.returnfristelementfromarray;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/SquoES5RxWr4CyX6G
import java.util.Arrays;
public class ReturnFristElementFromArray{
    public static int displayFristElement(int[] arrayOfElements){
        System.out.println("The Array Of All Elements Is: "+Arrays.toString(arrayOfElements));
        int fristElementFromArray = arrayOfElements[0];
        System.out.print("The Frist Element From The Array Is: ");
        return fristElementFromArray;
    }
    public static void main(String[] args){
        int fristElement = displayFristElement(new int[]{1 , 2 , 3});
        System.out.println(fristElement);
    }
}