package com.nit;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * Unit test for simple App.
 */
public class AppTest {

    /**
     * Rigorous Test :-)
     */
   @Test
    public void testwithpositive(){
    	int val1=10;
    	int val2=20;
    	int expected=30;
    	App app=new App(); 
    	int actual=app.sum(val1, val2);
    	assertEquals(expected,actual);
    }
   @Test
   public void testwithnegtaive(){
   	int val1=-10;
   	int val2=-20;
   	int expected=-30;
   	App app=new App(); 
   	int actual=app.sum(val1, val2);
   	assertEquals(expected,actual);
   }
   @Test
   public void testwithzero(){
   	int val1=0;
   	int val2=0;
   	int expected=0;
   	App app=new App(); 
   	int actual=app.sum(val1, val2);
   	assertEquals(expected,actual);
   }
       
}
