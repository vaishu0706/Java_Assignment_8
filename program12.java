import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();

		char ch = 'A';
		for(int i=1; i<=row; i++) {
	
			for(int j=1; j<=row; j++) {
				System.out.print(ch+++"\t");
			}
		System.out.println(" ");
		}
	}
}


