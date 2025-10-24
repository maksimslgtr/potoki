/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.mycompany.pr4_veselovmd.Task2;

/**
 *
 * @author Student
 */
public class Task2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Thread threadl = new Thread (new MyRunnable ("Поток 1"));
      Thread thread2 = new Thread (new MyRunnable("Поток 2"));
      Thread thread3 = new Thread (new MyRunnable("Поток 3")) ;


       threadl.start ();
       thread2.start () ; 
       thread3.start ();
    }
    
}


class MyRunnable implements Runnable {
     private String name;
     
     public MyRunnable(String name){
        this.name = name ;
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
    
     
   
     
        
   
        
    
         
   