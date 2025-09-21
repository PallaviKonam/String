
public class ChangeLowerCase {
	public static void main(String[]args) {
		String s="JAVA";
		System.out.println(s.toLowerCase());
		String str="JAVA";
		String res="";
		for(int i=0;i<str.length();i++) {
			res=res+((char)(str.charAt(i)+32));
		}
		System.out.println(res);
	}
}
