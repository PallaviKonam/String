
public class DuplicateBanana {
	public static void main(String[]args) {
		String s="banana";
		String res="";
		for(int i=0;i<s.length();i++) {
			char ch=s.charAt(i);
			for(int j=i+1;j<s.length();j++) {
				if(s.charAt(j)==ch) {
					if(res.indexOf(ch)==-1) {
						res=res+ch;
					}
					break;
				}
			}
		}
		System.out.println(res);
	}
}
