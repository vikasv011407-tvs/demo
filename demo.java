package first;

public class first {
	
	public static void main(String[] args) {
		
//		Arithmetic
		
		int a = 10;
		int b = 20;
		
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
		
		int c = a+b;
		System.out.println(c);
		
		
//		Assignment
		
		 a = 15;
		System.out.println(a);
		
		a+= 5;
		System.out.println(a);
		
		a-= 5;
		System.out.println(a);
		
		a*= 5;
		System.out.println(a);
		
		a/= 5;
		System.out.println(a);
		
		a%= 5;
		System.out.println(a);
		
//		Relational
		
		 a = 25;
		 b = 30;
		
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a==b);
		System.out.println(a!=b);
		System.out.println(a>=b);
		System.out.println(a<=b);
		
		
		
//		Logical
		
		
		 a = 35;
		 b = 40;
		
		System.out.println(a<b & a!=b);
		System.out.println(a<b | a!=b);
		System.out.println(!(a<b & a!=b));
		
		
//		Unary
		
	 a = 8;
		
		System.out.println(a++);
		System.out.println(a);
		System.out.println(++a);
		System.out.println(a);
		System.out.println(a++ + ++a);
		
		
		
	}
	

}
