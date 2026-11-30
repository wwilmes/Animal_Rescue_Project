import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

/*
 * Name: Wyatt Wilmes
 * Class: CS1050
 * Description: Animal Rescue Center Analysis - Iteration 02
 * Github link: https://github.com/wwilmes/Animal_Rescue_Project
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
		try {
			RescueCenter rescue = new RescueCenter("Happy Tails Rescue", 5);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\nEnding Analysis for: " + rescue.getRescueName());
			System.out.println("\n");
		} catch (FileNotFoundException exception) {
			System.out.println("Error: Unable to find file " + fileName);
		}

		displayProgramSummary();

		// ===== TEST 2 =====
		fileName = "rescue2.txt";
		try {
			RescueCenter rescue = new RescueCenter("Second Chance Rescue", 3);
			System.out.println("\nReading file: " + fileName);
			rescueSetUp(fileName, rescue);
			runAnalysis(rescue);
			System.out.println("\n");
		} catch (FileNotFoundException exception) {
			System.out.println("Error: Unable to find file " + fileName);
		}

		System.out.println("\nEnd of program");
	}

	// ================= SETUP =================
	public static void rescueSetUp(String fileName, RescueCenter rescue) throws FileNotFoundException {
		File inputFile = new File(fileName);
		Scanner fileScanner = new Scanner(inputFile);

		while (fileScanner.hasNext()) {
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
	public static void runAnalysis(RescueCenter rescue) throws FileNotFoundException {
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
	public static void displayProgramSummary() {
		System.out.println("**************************************");
		System.out.println("Animal Rescue Center Analysis");
		System.out.println("**************************************");
		System.out.println("Reads animal information from a text file");
		System.out.println("Displays each animal's weight category and weekly food");
		System.out.println("Calculates average daily and total weekly food");
		System.out.println("Writes rescue information and analysis to a file");
	}
}// end class

//================= ANIMAL CLASS =================
/**
 * Summary: Animal class creates our Animal objects that contain the name,
 * species, weight, and daily food amount. Assigns the animals a weight class
 * and calculates the weekly food amount. Also contains the animal analysis
 * displaying all the details associated with the animal.
 */
class Animal {
	private String name;
	private String species;
	private double weight;
	private double dailyFoodAmount;

	/**
	 * Purpose: To construct an Animal object with its associated attributes and
	 * food amount. 
	 * @param name animals name
	 * @param species animals species
	 * @param weight animals weight
	 * @param dailyFoodAmount the animals daily food amount
	 */
	public Animal(String name, String species, double weight, double dailyFoodAmount) {
		this.name = name;
		this.species = species;
		this.weight = weight;
		this.dailyFoodAmount = dailyFoodAmount;
	}

	/**
	 * Purpose: gets animal name 
	 * @return String name
	 */
	public String getName() {
		return name;
	}

	/**
	 * Purpose: gets animals daily food amount  
	 * @return double dailyFoodAmount
	 */
	public double getDailyFoodAmount() {
		return dailyFoodAmount;
	}

	/**
	 * Purpose: gets animals weight  
	 * @return double weight
	 */
	public double getWeight() {
		return weight;
	}

	/**
	 * Purpose: gets animals species 
	 * @return String species
	 */
	public String getSpecies() {
		return species;
	}

	/**
	 * Purpose: Calculates animals weekly food amount needed. 7 day span  
	 * @return animals weekly food amount as a double
	 */
	public double calculateWeeklyFood() {
		return dailyFoodAmount * 7;
	}

	/**
	 * Purpose: Determines the animals weight category based off their weight. 
	 * @return String weightCategory
	 */
	public String determineWeightCategory() {
		String weightCategory = "";

		if (weight < 20) {
			weightCategory = "Small";
		} else if (weight < 50) {
			weightCategory = "Medium";
		} else if (weight < 100) {
			weightCategory = "Large";
		} else {
			weightCategory = "Extra Large";
		}
		return weightCategory;
	}

	/**
	 * Purpose: Displays animal summary of all information per animal. Includes;
	 * name, species, weight, weight category, daily food and weekly food amount in
	 * cups  
	 * @return Void
	 */
	public void displayAnimalAnalysis() {
		System.out.println("Animal Name: " + name);
		System.out.println("Species: " + species);
		System.out.printf("Weight: %.1f lbs\n", weight);
		System.out.println("Weight Category: " + determineWeightCategory());
		System.out.printf("Daily Food: %.2f cups\n", dailyFoodAmount);
		System.out.printf("Weekly food amount: %.2f cups\n", calculateWeeklyFood());
		System.out.println("----------------------------------------");
	}
}// end Class

//================= RESCUE CENTER CLASS =================
/**
 * Summary: Animal rescue center stores an array of objects(our animals),
 * calculates the food needs for the animals within the rescue, and a summary of
 * a rescue containing capacity, current amount of animals and then writes the
 * animals and their associated attributes to a text file.
 */
class RescueCenter {
	private String rescueName;
	private Animal[] animals;
	private int animalCount;

	/**
	 * Purpose: Constructs our animal RescueCenter with the name and max capacity
	 * alloted. 
	 * @param rescueName the rescue centers name
	 * @param maxAnimals the max capacity of animals at the rescue 
	 */
	public RescueCenter(String rescueName, int maxAnimals) {
		this.rescueName = rescueName;
		this.animals = new Animal[maxAnimals];
		this.animalCount = 0;
	}

	/**
	 * Purpose: Gets the rescueName 
	 * @return String rescueName
	 */
	public String getRescueName() {
		return rescueName;
	}

	/**
	 * Purpose: gets the current amount of animals at the rescue
	 * @return int animalCount
	 */
	public int getAnimalCount() {
		return animalCount;
	}

	/**
	 * Purpose: Adds an animal to the rescue. If there is space available it will
	 * add till there is no space and then print an error stating what animal was
	 * not added including name and species. 
	 * @param newAnimal the Animal that is being added to the rescue
	 * @return void
	 */
	public void addAnimal(Animal newAnimal) {
		if (animalCount < animals.length) {
			animals[animalCount] = newAnimal;
			animalCount++;
		} else {
			System.out.println("****Error: " + rescueName + " Full!!!**** " + newAnimal.getName() + " the "
					+ newAnimal.getSpecies() + " Not added");
		}
	}

	/**
	 * Purpose: To display the summary of our Rescue. Includes the name of the
	 * rescue, the max amount of animals and the current amount. Finally loops
	 * through and displays each animals analysis. 
	 * @return Void
	 */
	public void displayAnimalResults() {
		System.out.println("\n========== " + rescueName + " Summary ==========");
		System.out.println(" ");
		System.out.println("Rescue Name: " + rescueName);
		System.out.println("Maximum number of animals: " + animals.length);
		System.out.println("Current number of animals: " + animalCount + "\n");
		for (int i = 0; i < animalCount; i++) {
			animals[i].displayAnimalAnalysis();
		}
	}

	/**
	 * Purpose: Calculates weekly food needs for the entire rescue. 
	 * @return double totalWeeklyFood in cups
	 */
	public double calculateTotalWeeklyFood() {
		double totalWeeklyFood = 0;
		for (int i = 0; i < animalCount; i++) {
			totalWeeklyFood = totalWeeklyFood + animals[i].calculateWeeklyFood();
		}
		return totalWeeklyFood;
	}

	/**
	 * Purpose: Calculates the combined average daily food for the rescue. 
	 * @return double average
	 */
	public double calculateAverageDailyFood() {
		double totalDailyFood = 0;
		for (int i = 0; i < animalCount; i++) {
			totalDailyFood = totalDailyFood + animals[i].getDailyFoodAmount();
		}
		double average = totalDailyFood / animalCount;
		return average;
	}

	/**
	 * Purpose: Displays any animals who have a daily food amount that is greater
	 * than the average daily food amount of the rescue. 
	 * @param average the average daily food of all animals in the rescue
	 * @return Void
	 */
	public void displayAnimalsAtOrAboveAverageDailyFood(double average) {
		System.out.println("Animals at or above the average daily food amount: ");
		for (int i = 0; i < animalCount; i++) {
			if (animals[i].getDailyFoodAmount() >= average) {
				System.out.print(animals[i].getName());
				System.out.printf(": %.2f cups%n", animals[i].getDailyFoodAmount());
			}
		}
	}

	/**
	 * Purpose: Writes the rescue center summary, animal details and food analysis to their rescue centers file. Prints absolute path of file. 
	 * @param fileName the name of the output text file
	 * @return Void
	 */
	public void writeAnimalsToFile(String fileName) throws FileNotFoundException {
		File outputFile = new File(fileName);
		PrintWriter fileWriter = new PrintWriter(outputFile);
		//Writes Rescue summary to file
		fileWriter.println("\n========== " + rescueName + " Summary ==========");
		fileWriter.println(" ");
		fileWriter.println("Rescue Name: "+ rescueName);
		fileWriter.println("Maximum number of animals: "+ animals.length);
		fileWriter.println("Current number of animals: "+ animalCount + "\n");
		//Writes each animal summary to file
		for (int i = 0; i < animalCount; i++) {
			fileWriter.println("Animal Name: " + animals[i].getName());
			fileWriter.println("Species: " + animals[i].getSpecies());
			fileWriter.printf("Weight: %.1f lbs%n", animals[i].getWeight());
			fileWriter.println("Weight Category: " + animals[i].determineWeightCategory());
			fileWriter.printf("Daily Food: %.2f cups%n", animals[i].getDailyFoodAmount());
			fileWriter.printf("Weekly food amount: %.2f cups%n", animals[i].calculateWeeklyFood());
			fileWriter.println("----------------------------------------");
		}
		double average = calculateAverageDailyFood();
		//Writes the Rescues food analysis to file
		fileWriter.println("\n========== " + rescueName + " Food Analysis ==========");
		fileWriter.println("Total number of animals: " + animalCount);
		fileWriter.printf("Total weekly food required: %.2f cups%n", calculateTotalWeeklyFood());
		fileWriter.printf("Average daily food amount: %.2f cups%n", average);
		fileWriter.println("Animals at or above the average daily food amount: ");
		for (int i = 0; i < animalCount; i++) {
			if (animals[i].getDailyFoodAmount() >= average) {
				fileWriter.print(animals[i].getName());
				fileWriter.printf(": %.2f cups%n", animals[i].getDailyFoodAmount());
			}
		}
		fileWriter.println("========================================");
		fileWriter.close();
		System.out.println("Results written to file: " + outputFile.getAbsolutePath());
	}
}// end class
