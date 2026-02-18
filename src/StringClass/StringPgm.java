package StringClass;

public class StringPgm {

	public static void main(String[] args) {
		// String program using methods
		
		String s ="hello";
		String sl="hello Oct Batch";
		String s2="Hello";
		
		//concat()
		System.out.println(s.concat(sl));
		System.out.println(3+5+s+8+2+sl); //out put 5+3=8 then s value then not possible because consider a string concat 8 and 2 print then sl value
		
		//contains()
		System.out.println(sl.contains(s));
		
		//equals() & equalsIgnoreCase()
		System.out.println(s.equals(s2));
		System.out.println(s.equalsIgnoreCase(s2));
		
		//startswith() & endswith()
		System.out.println(sl.startsWith("hello"));
		System.out.println(sl.endsWith("batch"));
		
		//trim()
		String s3="              welcome";
		System.out.println(s3);
		System.out.println(s3.trim());
		
		//length()
		String s4="Good Morning";
		System.out.println(s4.length());
		
		//charAt()
		System.out.println(s4.charAt(5));
		
		//substring()
		System.out.println(s4.substring(0, 4));
		
		//split()
		String s5="Hello welcome to Luminar";
		String[] ar=s5.split(" ");
		for(String v:ar)
		{
			System.out.println(v);
		}
		
		//toCharArray()
		char[] c=s5.toCharArray();
		for(char v1:c)
		{
			System.out.println(v1);
			
		}
		//replace()
		System.out.println(s5.replace("Hello","Hi"));
		
		//toUpperCase() & toLowerCase()
		System.out.println(s5.toUpperCase());
		System.out.println(s5.toLowerCase());
		
	}

}
