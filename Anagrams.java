

import java.util.Arrays;

public class Anagrams {
	public static void main(String[]args) {
		String a="silent";
		String b="listen";
		String res="";
		if(a.length()==b.length()) {
			char []ch1=a.toCharArray();
			char []ch2=b.toCharArray();
			Arrays.sort(ch1);
			Arrays.sort(ch2);
			String ares="";
			String bres="";
			for(int i=0;i<ch1.length;i++) {
				ares=ares+ch1[i];
			}
			for(int i=0;i<ch2.length;i++) {
				bres=bres+ch2[i];
			}
			if(ares.equals(bres)) {
				System.out.println("Is an Anagram");
			}else {
				System.out.println("Not an Anagram");
			}
		}
	}
}
