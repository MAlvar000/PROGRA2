package com.example;

import static org.junit.Assert.*;
import org.junit.Test;

public class AppTest {
   
    @Test
    public void testDividir(){
        App calc = new App();
        assertTrue(calc.dividir(4,2)==2);
    }

    @Test
    public void testDividirPorCero(){
        App calc = new App();
        try{
            calc.dividir(10,0);
             assertTrue(false);
        }catch(Exception e){
            assertTrue(true);
        }
        
    }

}



