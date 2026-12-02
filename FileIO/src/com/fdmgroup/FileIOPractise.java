/* *
 * Author MS
 * Program for checking File Class simple methods and to find contents of a directory
 * */

package com.fdmgroup;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

public class FileIOPractise {

	public static void main(String[] args) throws IOException {
		
		// accept file name or directory name through command line args
        
		
		String fname=args[0];
		
		// pass the filename or directory name to File object
        
		File f = new File(fname);
		
		  // apply File class methods on File object
		
		System.out.println("file name is "+f.getName());
		System.out.println("file path is "+f.getPath());
		System.out.println("absolute path is "+f.getAbsolutePath());
		System.out.println("if file exists "+f.exists());
		
		if(f.exists()) {
			System.out.println("is writable "+f.canWrite());
			System.out.println("is readable "+f.canRead());
			System.out.println("is a directory "+f.isDirectory());
			System.out.println("file size in bytes "+f.length());
		}
		
		//calling method to display contents of a directory
		contentsOfDirectory();
	
	}
	
	public static void contentsOfDirectory() throws IOException {
		
		// enter the path and dirname from keyboard
		BufferedReader br= new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter directory path");
		String dirpath=br.readLine();
		System.out.println("Enter the directory name");
		String dirname=br.readLine();
		
		// create File object with dirpath and dname
		File f= new File(dirpath, dirname);
		
		// if directory exists,then
        if (f.exists()) {
            // get the contents into arr[]
            // now arr[i] represent either a File or
            // Directory
            String arr[] = f.list();
            
            // find no. of entries in the directory
            int n = arr.length;
            
            // displaying the entries
            for (int i = 0; i < n; i++) {
                System.out.println(arr[i]);
             
            }
            
            System.out.println("No of entries in this directory " + n);
		
	}
        
        else
            System.out.println("Directory not found");

}
}
