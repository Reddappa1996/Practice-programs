package Programs;

public class Vowels {
	public static void main(String[] args) {
		String name="Reddappa";
		name="Reddappa".toLowerCase();
		for(int i=0;i<name.length();i++) {
			char ch=name.charAt(i);
			if("aeiou".indexOf(ch)>=0) {
				System.out.print(ch);
			}
		}
	}

}
