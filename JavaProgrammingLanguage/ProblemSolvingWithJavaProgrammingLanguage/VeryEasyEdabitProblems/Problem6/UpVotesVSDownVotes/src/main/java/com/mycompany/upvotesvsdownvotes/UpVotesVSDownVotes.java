/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.upvotesvsdownvotes;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/XJxu5LCnqN9K8SXm5
public class UpVotesVSDownVotes{
    public static int calcTotalVotes(int UpVotes , int DownVotes){
        System.out.println("The Up Votes Is = "+UpVotes);
        System.out.println("The Down Votes Is = "+DownVotes);
        int totalVotes = UpVotes - DownVotes;
        System.out.print("The Total Votes Is = ");
        return totalVotes;
    }
    public static void main(String[] args){
        int result = calcTotalVotes(132 , 132);
        System.out.println(result);
    }
}