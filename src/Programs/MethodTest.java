package Programs;

public class MethodTest {

	public static void main(String[] args) {
		MethodTest method=new MethodTest();
		method.helloTest("male");

	}
	public void helloTest(String gender) {
		String person=gender.equalsIgnoreCase("Male")? "Hello Sir":"Hello Maadam";
		System.out.println(person);
	} 

}
