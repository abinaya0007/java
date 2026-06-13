package Stringpractice;
import java.util.*;
public class strpractice {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String str = sc.nextLine();
		/*String rev = ""; //reverse a string
		for(int i =str.length()-1;i>=0;i--) {
			 rev+=str.charAt(i);
			
		}
		System.out.println(rev);*/
		
		/*String og = "";
		
		for(int i =str.length()-1;i>=0;i--) {
			og+=str.charAt(i);
			
		}
		if(str.equals(og)) {
			System.out.println("palindrome");
		}*/
		/*int count =0;
		for(int i =0;i<str.length();i++) {
		char ch = str.charAt(i);
		
		if(ch>='a' && ch<='z') {
			if(ch!='a'&&ch!='e'&&ch!='i'&&ch!='o'&&ch!='u') {
				count++;
			}
		}
			
		}
		System.out.println(count);*/
		
		//char count
		//System.out.println(str.length());
		
		//duplicate charc
		/*for(int i=0;i<str.length();i++) {
			int count =0;
			for(int j =0;j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
				count++;
				}
			}
			if(count>1&&str.indexOf(str.charAt(i)) == i) {
				System.out.println(str.charAt(i));
				
			}
		}*/
		
		//first non-repeated char
		/*for(int i=0;i<str.length();i++) {
			int count =0;
			for(int j=0;j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
					count++;
				}
					
				}
			if(count==1) {
				System.out.println(str.charAt(i));
				break;
			}
		}*/
		//string compression
		/*for(int i =0;i<str.length();i++) {
			int count =0;
			for(int j=0;j<str.length();j++) {
				if(str.charAt(i)==str.charAt(j)) {
					count++;
				}
				
				}
			if(count>1) {
				System.out.print(str.charAt(i)+count);
			}
		}*/
		int count =1;
		for(int i =0;i<str.length()-1;i++) {
			if(str.charAt(i)==str.charAt(i+1)) {
				count++;
			}else {
				System.out.print(str.charAt(i));
				System.out.print(count);
				count=1;
			}
		}
		System.out.print(str.charAt(str.length()-1));
		System.out.print(count);
		


		
	}

}
