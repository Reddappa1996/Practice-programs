package Programs;

public class Accorances {

	public static void main(String[] args) {
		String name="reddappa";
		char occurance='e';
		int count=0;
		for(char c:name.toCharArray()) {
			if(c==occurance) {
				count++;
			}
		}
		System.out.println("occurance of:" + occurance +" target:"+count);


	}

}
