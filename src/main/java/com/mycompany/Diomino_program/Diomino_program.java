/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.Diomino_program;
import java.util.Scanner;
/**
 *
 * @author CL2-PC
 */
public class Diomino_program {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Hello World!");
         System.out.println("Leyva, Adrian");
         
         System.out.println("Enter a number");
         int x = input.nextInt();
         System.out.println("Enter a number");
         int y = input.nextInt();
        
         int sum,diff,prod,qout;
         
         sum = x + y;
         diff = x - y;
         prod = x * y;
         qout = x / y;
         
         
         System.out.println("sum is" +sum);
          System.out.println("diff is" + diff);
           System.out.println("prod is" +prod);
           System.out.println("qout is" +qout);
    }
}
