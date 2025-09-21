
public class DulpicateChar {
	public static void main(String[]args) {
		String s="Programmer";
		String res="";
		for(int i=0;i<s.length();i++){
			char ch=s.charAt(i);
			boolean status=false;
			for(int j=0;j<res.length();j++) {
				if(res.charAt(j)==ch) {
					status=true;
					break;
				}
			}
			if(!status) {
				res=res+ch;
			}
		}
		System.out.println(res);
	}
}
