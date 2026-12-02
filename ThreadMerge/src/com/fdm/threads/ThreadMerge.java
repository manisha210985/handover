package com.fdm.threads;

import java.io.FileInputStream;
import java.io.FileOutputStream;

public class ThreadMerge implements Runnable{
	
	private int bufferSize;
	private String inputName;
	private int maxSegments;
	private FileOutputStream outFile;
	private static int segmentNumber=1;
	private static int nextSegment=1;
	
	
	public ThreadMerge(FileOutputStream output, String inName, int bufferSize,  int maxSegments) {
		
		this.bufferSize = bufferSize;
		this.inputName = inName;
		this.maxSegments = maxSegments;
		this.outFile = output;
	}
	
	@Override public void run() {
		mergeFile();
	}
	
	public void mergeFile() {
		int bytesRead=0;
		int segmentNo;
		FileInputStream input;
		byte[] buffer=new byte[bufferSize];
		
		try {
			while ((segmentNo = getNextSegment()) < maxSegments) {
				input = new FileInputStream(inputName+"."+segmentNo);
				
			}
		}
		
	}
	
	
	

}
