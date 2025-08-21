import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();

		for(int i=1; i<=row; i++) {
			int num1 = row;
			int num2 = 1;
			for(int j=1; j<=row; j++) {
				if(i%2==0) {
					System.out.print(num1--+"\t");

				} else {
					System.out.print(num2+++"\t");
				}
			}
		System.out.println(" ");
		}
	}
}


