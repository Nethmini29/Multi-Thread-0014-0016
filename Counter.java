/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package multithreadapp;

/**
 *
 * @author student
 */
public class Counter {
    private int count= 0;
    //synchronized method to ensure thread-safe access to the counter 
    public synchronized void increment(){
        count++;
    }
    public int getCount(){
        return count;
    }
}  

