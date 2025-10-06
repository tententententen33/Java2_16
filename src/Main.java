
public class Main {

	public static void main(String[] args) {
		DogData dogdata = new DogData();
		
		dogdata.name = "ポチ";
		dogdata.age = 3;
		
		DogDataPrinter printer = new DogDataPrinter();
		printer.printDogData(dogdata);
		
	}

}
