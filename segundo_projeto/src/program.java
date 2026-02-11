public class program {

	public static void main(String[] args) {
	
		String product1 = "Computer";
		String product2 = "Office desk";
	
		int age = 22;
		int code = 5290;
		char gender = 'F';
	
		double prince1 = 2100.0;
		double prince2 = 650.50;
		double measure = 53.234567;
			
		System.out.print(product1);
		System.out.printf(" which price is %.0f%n", prince1);
		
		System.out.print(product2);
		System.out.printf(" which price is %.1f%n", prince2);
		
		System.out.printf("%nRecord : %d years old, code %d and gender: %c%n", age, code, gender);
		
		System.out.printf("%nMeasue with eight decimal places: %.8f", measure);
		System.out.printf("%nRouded (three decimal places): %.3f", measure);
		System.out.printf("%nUS decimal point: %.3f", measure);
	
	}
}