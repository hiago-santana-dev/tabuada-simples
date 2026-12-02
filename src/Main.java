import java.util.Scanner;
public class Main {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Digite um numero:");
		int n = sc.nextInt();
		
		while (n <= 0) {
			System.out.println("O numero é invalido. Tente novamente");
			n = sc.nextInt();
		}
		
		for (int i=1; i<=10; i++) {
			int r = n * i;
			System.out.printf("%d x %d = %d%n", n, i, r);
		}
		
		
		sc.close();
		
	}
}
