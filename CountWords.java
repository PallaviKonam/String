
public class CountWords {
	public static void main(String[]args) {
		String s="Java is awesome";
		String[]a=s.trim().split("\\s+");
		int count=a.length;
		System.out.println(count);
		}
}
