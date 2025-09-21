
public class CharCaptial {
	public static void main(String[]args) {
		String s1="java is fun";
		String []b=s1.split(" ");
		String reslut1="";
		for(int i=0;i<b.length;i++) {
			reslut1=reslut1+b[i].substring(0,1).toUpperCase()+b[i].substring(1);
		}
		System.out.println(reslut1);
			
		}
}
