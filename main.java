import java.util.Scanner;

public class main {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		Person P1 = new Person();
		Person P2 = new Person();		
		
		System.out.println("Input first person name: ");
		P1.name = scan.next();
		
		System.out.println("Input first person age: ");
		P1.age = scan.nextInt();
		
		System.out.println("Input second person name: ");
		P2.name = scan.next();
		
		System.out.println("Input second person age: ");
		P2.age = scan.nextInt();
		
		System.out.println("p1 equals p2: " +P1.equals(P2));

		System.out.println("p1 same name as p2: " +P1.hasSameName(P2));
		
		System.out.println("p1 same age as p2: " +P1.hasSameAge(P2));
		
		System.out.println("p1 older than p2: " +P1.isOlderThan(P2));
		
		System.out.println("p1 younger than p2: " +P1.isYoungerThan(P2));
	}

}
