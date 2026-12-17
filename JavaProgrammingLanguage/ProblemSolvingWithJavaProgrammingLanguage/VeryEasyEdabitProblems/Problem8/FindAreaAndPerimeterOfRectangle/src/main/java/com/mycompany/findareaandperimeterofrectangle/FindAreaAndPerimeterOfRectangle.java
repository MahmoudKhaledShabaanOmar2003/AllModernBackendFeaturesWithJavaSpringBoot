/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.findareaandperimeterofrectangle;

/**
 *
 * @author moka
 */
// https://edabit.com/challenge/cMKLM7ExBd3TFJwPA
public class FindAreaAndPerimeterOfRectangle{
    public static int calcRectangleAreaAndPerimeter(int rectangleLength , int rectangleWidth){
        System.out.println("The Rectangle Length Is = "+rectangleLength);
        System.out.println("The Rectangle Width Is = "+rectangleWidth);
        int rectangleArea = rectangleLength * rectangleWidth;
        System.out.print("The Rectangle Area Is = "+rectangleArea+"\t");
        int rectanglePerimeter = 2 * (rectangleLength + rectangleWidth);
        System.out.print("The Rectangle Perimeter Is = ");
        return rectanglePerimeter;
    }
    public static void main(String[] args){
        int rectAreaPerimeter = calcRectangleAreaAndPerimeter(2 , 9);
        System.out.println(rectAreaPerimeter);
    }
}