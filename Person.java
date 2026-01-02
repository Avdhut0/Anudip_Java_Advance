import java.util.*;

public class Person {
	String name;
	int age;
	public Person(String string, int i) {
		// TODO Auto-generated constructor stub
	}
	void person(String name,int age){
		this.age=age;
		
		this.name=name;
	}
	public static void main(String[] args) {
		Person p=new Person("Avdhut", 21);
	    Person p1=new Person("Sam", 20);
	    
	    Scanner sc=new Scanner(System.in);
	    System.out.println("Enter age:");
	    int age=sc.nextInt();
	    sc.nextLine();
	    System.out.println("Enter name:");
	    String name=sc.nextLine();
	    
	    System.out.println("Enter Salary:");
	    double salary=sc.nextDouble();
	    System.out.println("\n name:"+name+" \n age:"+age+" \n salary"+salary);
	    
	    System.out.println("name:"+p.name);
	    System.out.println("age:"+p.age);
	    
	    System.out.println("name:"+p1.name);
	    System.out.println("age:"+p1.age);
	    // Integer a=null;
	}
}
