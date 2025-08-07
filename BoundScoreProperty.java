/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hw3_2;

import java.util.Scanner;

public class BoundScoreProperty {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LiveScoreBean lb = new LiveScoreBean();
        Subscriber1 s1 = new Subscriber1();
        Subscriber2 s2 = new Subscriber2();
        lb.addPropertyChangeListener(s1);
        lb.addPropertyChangeListener(s2);
        while(true){
            System.out.print("Enter Score ");
            String score = sc.nextLine();
            if(score.isEmpty()){
                System.out.println("End of Program");
                break;
            }
            lb.setScore(score);
        }
    }
    
}
