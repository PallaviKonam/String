
public class ASCIIValue {
	public static void main(String[]args) {
		String s="AB";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			System.out.println(ch+":"+(int)ch);
			System.out.println("__________________");
		}
		String s1="ABCabc";
		for(int i=0;i<s1.length();i++) {
			char ch=s1.charAt(i);
			System.out.println(ch +":"+(int)ch);
		}
	}
}
