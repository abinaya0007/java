package com.example.filehandling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

/*public class freading {
	public static void main(String[] args) throws IOException {
		FileReader fr  = new FileReader("C:\\Users\\HP\\OneDrive\\Desktop\\fh\\file.txt");
		int ch;
		while((ch=fr.read()) != -1) {
			{
				System.out.print((char) ch);
			}
			
		}
		fr.close();

	}
}*/
/*public class freading {
	public static void main(String[] args) throws IOException {
		BufferedReader bf  = new BufferedReader(
				new FileReader("C:\\Users\\HP\\OneDrive\\Desktop\\fh\\file.txt"));
		String line;
		while((line = bf.readLine())!=null) {
			System.out.println(line);
		}
		
		bf.close();
	}
}*/

public class freading {
	public static void main(String[] args) throws IOException {
		BufferedReader bf  = new BufferedReader(
				new FileReader("C:\\Users\\HP\\OneDrive\\Desktop\\fh\\file.txt"));
		String line;
		while((line = bf.readLine())!=null) {
			String[] word = line.split(" ");
//			for(String words:word) {
//				System.out.println(words);
//			}
			for(int i=0;i<word.length;i++) {
				System.out.println(word[i]);
			}
		
		bf.close();
	}
}
}


