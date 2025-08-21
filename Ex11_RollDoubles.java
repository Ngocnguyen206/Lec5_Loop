/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Lec5_if;
import java.util.*;
public class Ex11_RollDoubles {  public static void main(String[] args) {
        Random r = new Random();
        int d1, d2, c = 0;
        do {
            d1 = r.nextInt(6) + 1;
            d2 = r.nextInt(6) + 1;
            c++;
            System.out.println(d1 + " " + d2);
        } while (d1 != d2);
        System.out.println("Sau " + c + " lần");
    }
    
}
