import java.util.*;
class code {
	public static void main(String[]args) {
		char ch = 'A';
		for(int i=9; i>=1; i--) {
			if(i%2==1) {
				System.out.print(i+"\t");

			} else {
				System.out.print(ch+"\t");
			}
		ch++;
		}
	}
}


