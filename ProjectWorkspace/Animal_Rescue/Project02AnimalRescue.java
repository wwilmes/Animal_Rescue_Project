import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/*
 * Name: Wyatt Wilmes
 * Class: CS1050
 * Description: Animal Rescue Center Analysis - Iteration 02
 * 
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
}// end class

/*
 * Animal class creates our Animal objects that contain the name, species, weight, and daily food amount. 
 * Assigns the animals a weight class and calculates the weekly food amount. Also contains the animal analysis displaying all the details associated with the animal. 
 */
class Animal {
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;
	/*
	 * Purpose: To construct an Animal object with its associated attributes and food amount. 
	 * Parameters: String name, String species, double weight, double dailyFoodAmount
	 * Returns:N/A
	 */
	public Animal(String name, String species, double weight, double dailyFoodAmount) {
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;	
	}
	/*
	 * Purpose: gets animal name
	 * Parameters: None
	 * Returns: string name
	 */
	public String getName() {
		return name;
	}	
	/*
	 * Purpose: gets animals daily food amount
	 * Parameters: none
	 * Returns:double dailyFoodAmount
	 */
	public double getDailyFoodAmount() {
		return dailyFoodAmount;
	}	
	/*
	 * Purpose: gets animals weight
	 * Parameters: none
	 * Returns: double weight
	 */
	public double getWeight() {
		return weight;
	}
	/*
	 * Purpose: gets animals species
	 * Parameters: none
	 * Returns: String species
	 */
	public String getSpecies() {
		return species;
	}
	/*
	 * Purpose: Calculates animals weekly food amount needed. 7 day span
	 * Parameters: none
	 * Returns: animals weekly food amount as a double
	 */
	public double calculateWeeklyFood() {
		return dailyFoodAmount* 7;
	}
	/*
	 * Purpose: Determines the animals weight category based off their weight. 
	 * Parameters: none
	 * Returns: String weightCategory
	 */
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
	/*
	 * Purpose: Displays animal summary of all information per animal. Includes; name, species, weight, weight category, daily food and weekly food amount in cups
	 * Parameters: nones
	 * Returns: Void
	 */
	public void displayAnimalAnalysis() {
		System.out.println("Animal Name: "+ name);
		System.out.println("Species: "+ species);
		System.out.printf("Weight: %.2f lbs\n", weight);
		System.out.println("Weight Category: "+ determineWeightCategory());
		System.out.printf("Daily Food: %.2f cups\n", dailyFoodAmount);
		System.out.printf("Weekly food amount: %.2f cups\n", calculateWeeklyFood());
		System.out.println("----------------------------------------");
	}
}//end Class

/*
 * 
 */
class RescueCenter{
	private String rescueName;
	private Animal[] animals;
	private int animalCount;
	/*
	 * Purpose: 
	 * Parameters:
	 * Returns:
	 */
	public RescueCenter(String rescueName, int maxAnimals) {
		this.rescueName = rescueName;
		this.animals = new Animal[maxAnimals];
		this.animalCount = 0;
	}
	/*
	 * Purpose: 
	 * Parameters:
	 * Returns:
	 */
	public String getRescueName() {
		return rescueName;
	}
	/*
	 * Purpose: 
	 * Parameters:
	 * Returns:
	 */
	public int getAnimalCount() {
		return animalCount;
	}
	/*
	 * Purpose: 
	 * Parameters:
	 * Returns:
	 */
	public void addAnimal(Animal newAnimal) {
		if (animalCount < animals.length) {
			animals[animalCount] = newAnimal;
			animalCount++;
		} else {
			System.out.println("****Error: "+ rescueName +" Full!!!**** " + newAnimal.getName() + " the " + newAnimal.getSpecies() + " Not added");
		}
	}
	/*
	 * Purpose: 
	 * Parameters:
	 * Returns:
	 */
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
	/*
	 * Purpose: 
	 * Parameters:
	 * Returns:
	 */
	public double calculateTotalWeeklyFood(){	
		double totalWeeklyFood = 0;
		for(int i= 0; i < animalCount; i++)
		{
			totalWeeklyFood= totalWeeklyFood + animals[i].calculateWeeklyFood();
		}
		return totalWeeklyFood;
	}
	/*
	 * Purpose: 
	 * Parameters:
	 * Returns:
	 */
	public double calculateAverageDailyFood() {
		double totalDailyFood = 0;
		for (int i = 0; i < animalCount; i++)
		{
			totalDailyFood = totalDailyFood + animals[i].getDailyFoodAmount();
		}
		double average = totalDailyFood/ animalCount;
		return average;
	}
	/*
	 * Purpose: 
	 * Parameters:
	 * Returns:
	 */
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
	/*
	 * Purpose: 
	 * Parameters:
	 * Returns:
	 */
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
