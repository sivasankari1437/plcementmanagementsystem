package collections;

import java.util.*;
class NODE
{ 
	int id;
	String name;
	String Email;
	NODE(int id,String name,String email)
	{
		this.id=id;
		this.name=name;
		this.Email=email;
	}
	public String toString()
	{
		return id +" "+ name+" "+Email;
	}
	
}
class sample
{
	List<NODE> list=new ArrayList<>();
	HashSet<String> email=new HashSet<>();
	Queue<NODE> interview= new LinkedList<>();
	
	public void  reg(int id,String name,String Email)
	{
		if(!email.contains(Email))
		{
		 NODE n1=new NODE(id,name,Email);
		 email.add(Email);
		 list.add(n1);
		 interview.add(n1);
		}
		else
		{
		System.out.println("user already excits");
		return;
		}
	 }
	public  void display()
	{
		System.out.println(interview);
	}
}

public class Project {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		sample s1=new sample();
		while(true)
		{
		Scanner scanner=new Scanner(System.in);
		System.out.println("enter id number");
		int id=scanner.nextInt();
		scanner.nextLine();
		System.out.println("enter the name:");
		String name=scanner.nextLine();
		System.out.println("enter the email id:");
		String mail=scanner.nextLine();
		s1.reg(id, name, mail);
		s1.display();
		}
	}

}
