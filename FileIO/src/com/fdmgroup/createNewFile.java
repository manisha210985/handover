/**Author MS
 * Program to create new file using File and FileOutputStream class
 */
package com.fdmgroup;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStreamReader;

public class createNewFile {

	public static void main(String[] args) {
		
		//newFileUsingFileClass();
		newFileUsingFileOutputStreamClass();

	}

	private static void newFileUsingFileOutputStreamClass() {
		
		String fileName;
		
		try {	
				BufferedReader br=new BufferedReader(new InputStreamReader(System.in));								//Try catch block is used to handle exceptions as methods like readLine() and createNewFile() methods generates exception. 
				System.out.println("Enter File Name to be created");
				fileName=br.readLine();
				
				//create a new File
				FileOutputStream file1=new FileOutputStream(fileName+".txt");
				
				
				
		} catch (Exception ex1) {}
		
	}

	private static void newFileUsingFileClass() {
		
		String fileName;
		
		try {	
				BufferedReader br=new BufferedReader(new InputStreamReader(System.in));								//Try catch block is used to handle exceptions as methods like readLine() and createNewFile() methods generates exception. 
				System.out.println("Enter File Name to be created");
				fileName=br.readLine();
				
				//create a new File
				File file1=new File(fileName+".txt");
				file1.createNewFile();
				System.out.println("File created using File class "+file1.getName());
				
		} catch (Exception ex1) {}
		
	}

}
