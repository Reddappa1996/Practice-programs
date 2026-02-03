package Programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class StreamsPractice {

	public static void main(String[] args) {
		List<String> names=Arrays.asList("Reddy","Rahul","Vinodhini","Subhash");
		List<String> filteredNames=names.stream().filter(name->name.startsWith("R")).collect(Collectors.toList());
		filteredNames.forEach(System.out::println);
		
	}

}
