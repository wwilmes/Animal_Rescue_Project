import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/*
 * Name: Wyatt Wilmes
 * Class: CS1050
 * Description: Animal Rescue Center Analysis - Iteration 02
 */
public class Project02AnimalRescue {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		displayProgramSummary();

		// ===== TEST 1 =====
		String fileName = "rescue1.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Happy Tails Rescue", 5);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\nEnding Analysis for: " + rescue.getRescueName());
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		displayProgramSummary();

		// ===== TEST 2 =====
		fileName = "rescue2.txt";
		try
		{
			RescueCenter rescue = new RescueCenter("Second Chance Rescue", 3);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\n");
		} catch (FileNotFoundException exception)
		{
			System.out.println("Error: Unable to find file " + fileName);
		}

		System.out.println("\nEnd of program");
	}

	// ================= SETUP =================
	public static void rescueSetUp(String fileName, RescueCenter rescue) throws FileNotFoundException
	{
		File inputFile = new File(fileName);
		Scanner fileScanner = new Scanner(inputFile);

		while (fileScanner.hasNext())
		{
			// Add code to read the values from the file
			// Implement using lecture and Dealership Example
			String name = fileScanner.next();
			String species = fileScanner.next();
			double weight = fileScanner.nextDouble();
			double dailyFoodAmount = fileScanner.nextDouble();

			Animal animal = new Animal(name, species, weight, dailyFoodAmount);
			rescue.addAnimal(animal);
		}

		fileScanner.close();
	}

	// ================= ANALYSIS =================
	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException
	{
		rescue.displayAnimalResults();

		System.out.println("\n========== " + rescue.getRescueName() + " Food Analysis ==========");
		System.out.println("Total number of animals: " + rescue.getAnimalCount());
		System.out.printf("Total weekly food required: %.2f cups%n", rescue.calculateTotalWeeklyFood());

		double average = rescue.calculateAverageDailyFood();
		System.out.printf("Average daily food amount: %.2f cups%n", average);
		rescue.displayAnimalsAtOrAboveAverageDailyFood(average);
		System.out.println("========================================");

		String outputFileName = rescue.getRescueName().replace(" ", "") + ".txt";
		rescue.writeAnimalsToFile(outputFileName);
	}

	// ================= DISPLAY =================
	public static void displayProgramSummary()
	{
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************");
		System.out.println("Reads animal information from a text file");
		System.out.println("Displays each animal's weight category and weekly food");
		System.out.println("Calculates average daily and total weekly food");
		System.out.println("Writes rescue information and analysis to a file");
	}
		//Test Animal Class and Rescue Class 
		/*
		 *Test methods. 
		 
		RescueCenter center = new RescueCenter("Testy Test Rescue", 2);
		System.out.println("Prior animal count: " + center.getAnimalCount());
		System.out.println("Rescue Center Name: "+ center.getRescueName());
		
		Animal animal0 = new Animal ("Rio", "Bird", .07, 2);
		Animal animal1 = new Animal ("Oliver", "Cat", 12.5, 4.0);
		Animal animal2 = new Animal ("Stella", "Dog", 50.0, 3.0);
		
		center.addAnimal(animal0);
		center.addAnimal(animal1);
		center.addAnimal(animal2);
		System.out.println("Animal count after adding animals: "+center.getAnimalCount());
		center.displayAnimalResults();
		System.out.println("Calculated total weekly food: "+ center.calculateTotalWeeklyFood());
		System.out.println("Calculated avg daily food: "+center.calculateAverageDailyFood());
		double average = center.calculateAverageDailyFood();
		center.displayAnimalAtOrAboveAverageDailyFood(average);
		/*
		System.out.println("Name: " + animal1.getName());
		System.out.println("Species: "+ animal1.getSpecies());
		System.out.println("Weight: "+ animal1.getWeght());
		System.out.println("Daily Food: "+ animal1.getDailyFoodAmount());
		System.out.println("Weekly Food: "+ animal1.calculateWeeklyFood());
		System.out.println("Weight Category: "+ animal1.determineWeightCategory());
		System.out.println("Animal Analysis for both animals: ");
		animal1.displayAnimalAnalysis();
		animal2.displayAnimalAnalysis();
		*/
}// end class
class Animal {
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;
	
	public Animal(String name, String species, double weight, double dailyFoodAmount) {
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;	
	}
	public String getName() {
		return name;
	}	
	public double getDailyFoodAmount() {
		return dailyFoodAmount;
	}
	public double getWeght() {
		return weight;
	}
	public String getSpecies() {
		return species;
	}
	public double calculateWeeklyFood() {
		return dailyFoodAmount* 7;
	}
	public String determineWeightCategory() {
		String weightCategory = "";
		
		if (weight < 20){
			weightCategory = "Small";
		}
		else if (weight < 50){
			weightCategory = "Medium";
		}
		else if (weight < 100){
			weightCategory = "Large";
		}
		else{
			weightCategory = "Extra Large";
		}
		return weightCategory;
	}
	public void displayAnimalAnalysis() {
		System.out.println("=====Animal Summary=====");
		System.out.println("Animal Name: "+ name);
		System.out.println("Species: "+ species);
		System.out.printf("Weight: %.2f lbs\n", weight);
		System.out.println("Weight Category: "+ determineWeightCategory());
		System.out.printf("Daily Food: %.2f cups\n", dailyFoodAmount);
		System.out.printf("Weekly food amount: %.2f cups\n", calculateWeeklyFood());
		System.out.println("----------------------------------------");
	}
}//end Class
class RescueCenter{
	private String rescueName;
	private Animal[] animals;
	private int animalCount;
	
	public RescueCenter(String rescueName, int maxAnimals) {
		this.rescueName = rescueName;
		this.animals = new Animal[maxAnimals];
		this.animalCount = 0;
	}
	public String getRescueName() {
		return rescueName;
	}
	public int getAnimalCount() {
		return animalCount;
	}
	public void addAnimal(Animal newAnimal) {
		if (animalCount < animals.length) {
			animals[animalCount] = newAnimal;
			animalCount++;
		} else {
			System.out.println("****Error: "+ rescueName +" Full!!!**** " + newAnimal.getName() + " the " + newAnimal.getSpecies() + " Not added");
		}
	}
	public void displayAnimalResults() {
		System.out.println("\n========== "+ rescueName + " Summary ==========");
		System.out.println(" ");
		System.out.println("Rescue Name: " + rescueName);
		System.out.println("Maximum number of animals: "+ animals.length);
		System.out.println("Current number of animals: "+ animalCount + "\n");  
		for(int i = 0; i < animalCount; i++) {
			animals[i].displayAnimalAnalysis();
		}
	}
	public double calculateTotalWeeklyFood(){	
		double totalWeeklyFood = 0;
		for(int i= 0; i < animalCount; i++)
		{
			totalWeeklyFood= totalWeeklyFood + animals[i].calculateWeeklyFood();
		}
		return totalWeeklyFood;
	}
	public double calculateAverageDailyFood() {
		double totalDailyFood = 0;
		for (int i = 0; i < animalCount; i++)
		{
			totalDailyFood = totalDailyFood + animals[i].getDailyFoodAmount();
		}
		double average = totalDailyFood/ animalCount;
		return average;
	}
	public void displayAnimalsAtOrAboveAverageDailyFood(double average) {
		System.out.println("Animals at or above the average daily food amount: ");
		for (int i = 0; i < animalCount; i++)
		{
			if(animals[i].getDailyFoodAmount() >= average)
			{
				System.out.print(animals[i].getName());
				System.out.printf(": %.2f cups%n", animals[i].getDailyFoodAmount(), animals[i].getDailyFoodAmount());
			}
		}
	}
	public void writeAnimalsToFile(String fileName) throws FileNotFoundException {
		File outputFile = new File (fileName);
		PrintWriter fileWriter = new PrintWriter(outputFile);
		for(int i = 0; i < animalCount; i++) {
			fileWriter.println(animals[i].getName()+" "+ animals[i].getSpecies()+ " " + animals[i].getWeght()+ " "+ animals[i].getDailyFoodAmount());
		}
		fileWriter.close();
		System.out.println("Results written to file: " + outputFile.getAbsolutePath());
	}
}//end class
