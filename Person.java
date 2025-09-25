
public class Person {
	public int age;
	public String name;
	
	public Person(String name, int age) {
		setName(name);
		setAge(age);
	}
	
	public Person() {
		this.name = "";
		this.age = 0;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
	public void setPeron(String name, int age) {
		this.name = "";
		this.age = 0;
	}
	public boolean equals(Person other) {
		return this.name.equals(other.name) && this.age == other.age;	
	}
	public boolean hasSameName(Person other) {
		return this.name.equals(other.name);
	}
	public boolean hasSameAge(Person other) {
		return this.age == other.age;
	}
	public boolean isOlderThan(Person other) {
		return this.age > other.age;
	}
	public boolean isYoungerThan(Person other) {
		return this.age < other.age;
	}
}
