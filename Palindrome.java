

public class Palindrome {
	public static void main(String[]args) {
		String s="madam";
		String rev="";
		for(int i=0;i<s.length();i++) {
			rev=rev+s.charAt(i);
		}
		if(s.equals(rev)) {
			System.out.println("is palindrome");
		}else {
			System.out.println("is not a palindrome");
		}
	}
}
