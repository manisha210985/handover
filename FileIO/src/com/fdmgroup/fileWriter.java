package com.fdmgroup;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;

public class fileWriter {

    public static void main(String[] args) throws Exception
    {
 
        // File to read from is passed as parameter
        File file = new File("C:\\Users\\manisha.singh\\eclipse-workspace\\FileIO\\New folder\\child folder\\filetoread.txt");
 
        // Note:  Double backquote is to avoid compiler
        // interpret words
        // like \test as \t (ie. as a escape sequence)
 
        // Creating an object of BufferedReader class
        BufferedReader br = new BufferedReader(new FileReader(file));
        FileOutputStream outputStream = null;
 
        // Declaring a string variable
        String st;
        // Condition holds true till
        // there is character in a string
        try{
        	outputStream = new FileOutputStream("C:\\\\Users\\\\manisha.singh\\\\eclipse-workspace\\\\FileIO\\\\New folder\\\\child folder\\\\filetowrite.txt");
        while ((st = br.readLine()) != null) 
        {
        	byte[] strToBytes=st.getBytes();
        	outputStream.write(strToBytes);
        } 
        }
        catch(IOException e) {
        	
        	System.out.println(e.getMessage());
        	
        }
 
        }
        
    }


