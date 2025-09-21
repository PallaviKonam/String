
public class CountChar {
	public static void main(String[]args) {
		String s="banana";
		char ch='a';
		int c=0;
		for(int i=0;i<s.length();i++) {
			if(ch==s.charAt(i)) {
				c++;
			}
		}
		System.out.println(c);
	}
}
