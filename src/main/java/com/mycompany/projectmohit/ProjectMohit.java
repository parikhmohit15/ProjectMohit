/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.projectmohit;

import java.util.Scanner;

/**
 *
 * @author parik
 */
public class ProjectMohit {

    public static void main(String[] args) {
        System.out.println("Hello World!");
        Scanner input = new Scanner(System.in);
        System.out.print("NAME: ");
        String name = input.nextLine();
        System.out.println("HI, " + name);

        input.close();
    
    }
}
