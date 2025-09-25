
public class PersonTest {
	
	public static void main(String[] args) {
	Person p1 = new Person("Alice", 25);
	Person p2 = new Person("Bob", 30);
	Person p3 = new Person("Alice", 25);
	Person p4 = new Person("Alice", 30);
	
	System.out.println("p1 equals p3(true): " +p1.equals(p3));
	System.out.println("p1 equals p2(false): " +p1.equals(p2));
	
	System.out.println("p1 same name as p4(true): " +p1.hasSameName(p4));
	System.out.println("p1 same name as p2(false): " +p1.hasSameName(p2));
	
	System.out.println("p1 same age as p3(true): " +p1.hasSameAge(p3));
	System.out.println("p1 same age as p2(false): " +p1.hasSameAge(p2));
	
	System.out.println("p2 older than p1(true): " +p2.isOlderThan(p1));
	System.out.println("p1 older than p2(false): " +p1.isOlderThan(p2));
	
	System.out.println("p1 younger than p2(true): " +p1.isYoungerThan(p2));
	System.out.println("p2 younger than p1(false): " +p2.isYoungerThan(p1));
	}
}
