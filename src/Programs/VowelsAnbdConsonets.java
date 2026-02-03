

package Programs;

public class VowelsAnbdConsonets {
	public static void main(String [] args) {
		String s ="Interview Preparation";
		s ="Interview Preparation".toLowerCase();
		/*System.out.println("Vowels: ");
		for(char ch:s.toCharArray()) {
			if(ch>='a' && ch<='z') {
				if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
					System.out.println(ch);
				}
			}
			
	}
		System.out.println("Consonets: ");
	for(char ch:s.toCharArray()) {
		if(ch>='a' && ch<='z') {
			if(!(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')) {
				System.out.println(ch);
			}
			}
		}
	

}*/
		int vowels;
		int consonet;
		for(char ch:s.toCharArray()) {
			if(ch>='a' && ch<='z') {
				if("aeiou".indexOf(ch)>=0) {
					vowels++;
				}else {
						consonet++;
					
				}
			}
			System.out.println("Vowels:" +vowels);
			System.out.println("Vowels:" +consonet);
			
		}
	}
}
