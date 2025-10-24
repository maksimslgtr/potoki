/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_veselovmd.Task2.Task3;

import java.util.Scanner;

/**
 *
 * @author Student
 */
public class Task3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
          Scanner scanner = new Scanner (System. in);
          
          System. out.print ("Введите задержку для первого потока (в миллисекундах)");
          int delayl = scanner.nextInt ();
          
          System.out.print ("Введите задержку для второго потока (в миллисекундах): ");
          int delay2 = scanner.nextInt ();
          
          System. out.print ("Введите задержку для третьего потока (в миллисекундах):");
          int delay3 = scanner.nextInt();
        int delay1 = 0;
          
          
          Thread threadl = new MyThreadWithDelay("Поток 1", delay1);
          Thread thread2 = new MyThreadWithDelay("Поток 2", delay2);
          Thread thread3 = new MyThreadWithDelay("Поток 3", delay3);
          
          
          threadl.start ();
          thread2.start () ; 
          thread3.start ();
          
          try {
               threadl.join ();
               thread2.join () ; 
               thread3.join ();
               } catch (InterruptedException e){
                e.printStackTrace();
              
          }
          System.out.println("Все потоки завершили выполнение.");
    }
    
}


class MyThreadWithDelay extends Thread {
     private String name;
     private int delay;
     
  public MyThreadWithDelay(String name,int delay){
        this.name = name;
        this.delay = delay;
  }
  
      public void run() {
        for (int i = 0; i<5; i++) {
            System.out.println(name + ": " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e){
                e.printStackTrace();
            }
        }
    }
}
    