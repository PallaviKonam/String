
public class CheckinSubStrings {
	public static void main(String[]args) {
		String s="Welcome to Java";
		String substr="Java";
		System.out.println(s.contains(substr));
		String a="Welcome to java";
		String b="java";
		if(a.indexOf(b)!=-1) {
			System.out.println("Is a substring");
		}else {
			System.out.println("Not a substring");
		}
	}
}
