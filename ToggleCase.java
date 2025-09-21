
public class ToggleCase {
	public static void main(String[] args) {
		String s="JaVa";
		String res="";
		char []a=s.toCharArray();
		for(int i=0;i<a.length;i++) {
			char ch=a[i];
			if(ch>='A'&&ch<='Z') {
				res=res+(char)+(ch+32);
			}else if(ch>='a'&&ch<='z') {
				res=res+(char)+(ch-32);
			}else {
				res=res+ch;
			}
		}
		System.out.println(res);
	}
}
