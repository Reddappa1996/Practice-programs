package Programs;

public class StringManupulation {

		public String stringManu() {
		String password="Sucessfully logedin to 'Reddappa' application";
		String[] passwordText1=password.split("'");
		//array[0]=Sucessfully logedin to '
		//array[1]=Reddappa' application
		
		String[] passwordText2=passwordText1[1].split("'");
		return passwordText2[0];
	
	}
}
