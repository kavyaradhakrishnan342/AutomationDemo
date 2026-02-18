package basicpackage;

public class Operators {

	public static void main(String[] args) {
		// Arithmetics Operators -->+,-,*,/
		
		int a=40;
		int b=20;
		
		System.out.println("a+b= "+(a+b));
		System.out.println("a-b= "+(a-b));
		System.out.println("a*b= "+(a*b));
		System.out.println("a/b= "+(a/b)); //return quotient
		System.out.println("a%b= "+(a%b)); //return reminder
		
		//Relational Operators
		
		int v1=30, v2=25;
		System.out.println("v1>v2= "+(v1>v2));
		System.out.println("v1<v2= "+(v1<v2));
		System.out.println("v1<=v2= "+(v1<=v2));
		System.out.println("v1>=v2= "+(v1>=v2));
		System.out.println("v1!=v2= "+(v1!=v2));
		System.out.println("v1==v2= "+(v1==v2));
		
		//Assignment operators
		
		int c=a; //c=40
		System.out.println(a+=b);//a=a+b
		System.out.println(a-=b);//a=a-b
		System.out.println(a*=b);//a=a*b
		System.out.println(a/=b);//a=a/b
		
		//Logical operators
	//	A    B   A&&B    A||B  !A  !B
    //  0    0    0       0     1   1
	//	1    0    0       1     0   1
	//	0    1    0       1     1   0
	//	1    1    1       1     0   0
		
		String userName="Abc";
		String passWord="Abc123";
		
		System.out.println(userName=="Abc"&&passWord=="abc12"); //false
		System.out.println(userName=="Abc"||passWord=="Abc12"); //true
		System.out.println(!(userName=="Abc")); //false
		
		//Unary operators ---> ++, --
		// ++ = increment by 1, -- = decrement by 1, pre increment and post increment
		
		int v3=4;
		System.out.println(v3++); //4
		System.out.println(++v3); //6
		System.out.println(v3--); //6
		System.out.println(--v3); //4
		
		//Ternary operators ?:
		// varaiable_name=condition?exp1:exp2
		int c1=45,d1=25;
		String s1=c1>d1?"c1 is greater":"d1 is greater";
		System.out.println(s1);
		
		
	}

}
