import java.util.*;
class code {
	public static void main(String[]args) {
		char ch1 = 'A';
		char ch2 = 'a';
		for(int i=1; i<=9; i++) {
			if(i%2==1) {
				System.out.print(ch1+"\t");

			} else {
				System.out.print(ch2+"\t");
			}
		ch1++;
		ch2++;
		}
	}
}


