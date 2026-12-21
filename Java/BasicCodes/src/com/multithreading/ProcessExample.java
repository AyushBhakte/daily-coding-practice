package com.multithreading;

import java.io.IOException;

public class ProcessExample {

	public static void main(String[] args) throws IOException {
		
		ProcessBuilder pb = new ProcessBuilder ("notepad.exe");
		ProcessBuilder pb1 = new ProcessBuilder ("calc.exe");
		ProcessBuilder pb2 = new ProcessBuilder ("C:\\Program Files\\Microsoft Office\\root\\Office16\\WINWORD.EXE");
		
		pb.start();
		pb1.start();
		pb2.start();
	}

}
