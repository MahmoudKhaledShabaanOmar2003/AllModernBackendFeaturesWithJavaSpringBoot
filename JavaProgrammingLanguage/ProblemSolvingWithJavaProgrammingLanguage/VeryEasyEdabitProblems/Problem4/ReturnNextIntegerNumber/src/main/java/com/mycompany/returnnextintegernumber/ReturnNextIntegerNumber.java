/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.returnnextintegernumber;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/Qir2pQ2Qp3uwrfJNZ
public class ReturnNextIntegerNumber{
    public static int nextIntegerNumber(int intNum){
        System.out.println("The Integer Number Passed Is = "+intNum);
//        intNum++;
//        ++intNum;
//        intNum += 1;
        intNum = intNum + 1;
        System.out.print("The Next Integer Number Is = ");
        return intNum;
    }
    public static void main(String[] args){
        int nextInt = nextIntegerNumber(0);
        System.out.println(nextInt);
    }
}