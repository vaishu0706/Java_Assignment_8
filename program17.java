import java.util.*;
class code {
	public static void main(String[]args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Row:");
		int row = sc.nextInt();

		int num = 1;
		char ch = 'A';
		for(int i=1; i<=row; i++) {
			
			for(int j=1; j<=row; j++) {
				if((i+j)%2==0) {
					System.out.print(num+"\t");
					num++;
					ch++;

				} else {
					System.out.print(ch+"\t");
					ch++;
					num++;
				}
			}
		System.out.println(" ");
		}
	}
}


