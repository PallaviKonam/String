
public class CountFont {
	public static void main(String[] args) {
		String s="JaVa123";
		String res="";
		int lc=0;
		int uc=0;
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			if(ch>='A'&&ch<='Z') {
				res=res+uc++;
			}else if(ch>='a'&&ch<='z') {
				res=res+lc++;
			}else {
				res=res+s;
			}
		}
		System.out.println("Lower count:"+lc);
		System.out.println("Upper count:"+uc);
		
	}
}
