import java.util.ArrayList;
import java.util.Scanner;

public class Driver {

	private static ArrayList<Dog> dogList = new ArrayList<Dog>();
	private static ArrayList<Monkey> monkeyList = new ArrayList<Monkey>();

	public static void main(String[] args) {

		initializeDogList();
		initializeMonkeyList();

		Scanner scanner = new Scanner(System.in);
		String choice = "";

		while (!choice.equalsIgnoreCase("q")) {

			displayMenu();
			choice = scanner.nextLine();

			switch (choice) {
			case "1":
				intakeNewDog(scanner);
				break;

			case "2":
				intakeNewMonkey(scanner);
				break;

			case "3":
				reserveAnimal(scanner);
				break;

			case "4":
				printAnimals("dog");
				break;

			case "5":
				printAnimals("monkey");
				break;

			case "6":
				printAnimals("available");
				break;

			case "q":
				System.out.println("Exiting application.");
				break;

			default:
				System.out.println("Invalid menu option.");
			}
		}

		scanner.close();

	}

	// This method prints the menu options
	public static void displayMenu() {
		System.out.println("\n\n");
		System.out.println("\t\t\t\tRescue Animal System Menu");
		System.out.println("[1] Intake a new dog");
		System.out.println("[2] Intake a new monkey");
		System.out.println("[3] Reserve an animal");
		System.out.println("[4] Print a list of all dogs");
		System.out.println("[5] Print a list of all monkeys");
		System.out.println("[6] Print a list of all animals that are not reserved");
		System.out.println("[q] Quit application");
		System.out.println();
		System.out.println("Enter a menu selection");
	}

	// Adds dogs to a list for testing
	public static void initializeDogList() {
		Dog dog1 = new Dog("Spot", "German Shepherd", "male", "1", "25.6", "05-12-2019", "United States", "intake",
				false, "United States");
		Dog dog2 = new Dog("Rex", "Great Dane", "male", "3", "35.2", "02-03-2020", "United States", "Phase I", false,
				"United States");
		Dog dog3 = new Dog("Bella", "Chihuahua", "female", "4", "25.6", "12-12-2019", "Canada", "in service", true,
				"Canada");

		dogList.add(dog1);
		dogList.add(dog2);
		dogList.add(dog3);
	}

	// Adds monkeys to a list for testing
	// Optional for testing
	public static void initializeMonkeyList() {

		// Optimal test monkey

		Monkey monkey1 = new Monkey("George", "Capuchin", "male", "3", "18", "04-12-2020", "Brazil", "in service",
				false, "Brazil", "15", "20", "25");

		monkeyList.add(monkey1);
	}

	// Complete the intakeNewDog method
	// The input validation to check that the dog is not already in the list
	// is done for you
	public static void intakeNewDog(Scanner scanner) {
		System.out.println("What is the dog's name?");
		String name = scanner.nextLine();

		for (Dog dog : dogList) {
			if (dog.getName().equalsIgnoreCase(name)) {
				System.out.println("\n\nThis dog is already in our system\n\n");
				return; // returns to menu
			}
		}

		// Add the code to instantiate a new dog and add it to the appropriate list
		System.out.println("What is the dog's breed?");
		String breed = scanner.nextLine();

		System.out.println("What is the dog's gender?");
		String gender = scanner.nextLine();

		System.out.println("What is the dog's age?");
		String age = scanner.nextLine();

		System.out.println("What is the dog's weight?");
		String weight = scanner.nextLine();

		System.out.println("What is the acquisition date?");
		String acquisitionDate = scanner.nextLine();

		System.out.println("What is the acquisition country?");
		String acquisitionCountry = scanner.nextLine();

		System.out.println("What is the training status?");
		String trainingStatus = scanner.nextLine();

		System.out.println("What is the in-service country?");
		String inServiceCountry = scanner.nextLine();

		Dog dog = new Dog(name, breed, gender, age, weight, acquisitionDate, acquisitionCountry, trainingStatus, false,
				inServiceCountry);

		dogList.add(dog);

		System.out.println("Dog added successfully.");
	}

	// Complete reserveAnimal
	// You will need to find the animal by animal type and in service country

	public static void reserveAnimal(Scanner scanner) {

		System.out.println("Enter animal type:");
		String animalType = scanner.nextLine();

		System.out.println("Enter service country:");
		String serviceCountry = scanner.nextLine();

		if (animalType.equalsIgnoreCase("dog")) {

			for (Dog dog : dogList) {

				if (dog.getInServiceCountry().equalsIgnoreCase(serviceCountry) && !dog.getReserved()
						&& dog.getTrainingStatus().equalsIgnoreCase("in service")) {

					dog.setReserved(true);

					System.out.println("Dog reserved successfully.");
					return;
				}
			}
		}

		else if (animalType.equalsIgnoreCase("monkey")) {

			for (Monkey monkey : monkeyList) {

				if (monkey.getInServiceCountry().equalsIgnoreCase(serviceCountry) && !monkey.getReserved()
						&& monkey.getTrainingStatus().equalsIgnoreCase("in service")) {

					monkey.setReserved(true);

					System.out.println("Monkey reserved successfully.");
					return;
				}
			}
		}

		System.out.println("No available animal found.");
	}

	public static void intakeNewMonkey(Scanner scanner) {

		System.out.println("What is the monkey's name?");
		String name = scanner.nextLine();

		// Check if monkey already exists
		for (Monkey monkey : monkeyList) {
			if (monkey.getName().equalsIgnoreCase(name)) {
				System.out.println("\n\nThis monkey is already in our system\n\n");
				return;

			}
		}

		System.out.println("What is the species?");
		String species = scanner.nextLine();

		// Validate monkey species
		if (!species.equalsIgnoreCase("Capuchin") && !species.equalsIgnoreCase("Guenon")
				&& !species.equalsIgnoreCase("Macaque") && !species.equalsIgnoreCase("Marmoset")
				&& !species.equalsIgnoreCase("Squirrel Monkey") && !species.equalsIgnoreCase("Tamarin")) {

			System.out.println("Invalid monkey species.");
			return;
		}

		System.out.println("What is the gender?");
		String gender = scanner.nextLine();

		System.out.println("What is the age?");
		String age = scanner.nextLine();

		System.out.println("What is the weight?");
		String weight = scanner.nextLine();

		System.out.println("What is the acquisition date?");
		String acquisitionDate = scanner.nextLine();

		System.out.println("What is the acquisition country?");
		String acquisitionCountry = scanner.nextLine();

		System.out.println("What is the training status?");
		String trainingStatus = scanner.nextLine();

		System.out.println("What is the in-service country?");
		String inServiceCountry = scanner.nextLine();

		System.out.println("What is the tail length?");
		String tailLength = scanner.nextLine();

		System.out.println("What is the height?");
		String height = scanner.nextLine();

		System.out.println("What is the body length?");
		String bodyLength = scanner.nextLine();

		Monkey monkey = new Monkey(name, species, gender, age, weight, acquisitionDate, acquisitionCountry,
				trainingStatus, false, inServiceCountry, tailLength, height, bodyLength);

		monkeyList.add(monkey);

		System.out.println("Monkey added successfully.");
	}

	// Complete printAnimals
	// Include the animal name, status, acquisition country and if the animal is
	// reserved.
	// Remember that this method connects to three different menu items.
	// The printAnimals() method has three different outputs
	// based on the listType parameter
	// dog - prints the list of dogs
	// monkey - prints the list of monkeys
	// available - prints a combined list of all animals that are
	// fully trained ("in service") but not reserved
	// Remember that you only have to fully implement ONE of these lists.
	// The other lists can have a print statement saying "This option needs to be
	// implemented".
	// To score "exemplary" you must correctly implement the "available" list.
	public static void printAnimals(String listType) {

	    if (listType.equalsIgnoreCase("dog")) {

	        for (Dog dog : dogList) {

	            System.out.println(
	                    dog.getName() + " | "
	                    + dog.getTrainingStatus() + " | "
	                    + dog.getAcquisitionLocation() + " | "
	                    + dog.getReserved());
	        }
	    }

	    else if (listType.equalsIgnoreCase("monkey")) {

	        for (Monkey monkey : monkeyList) {

	            System.out.println(
	                    monkey.getName() + " | "
	                    + monkey.getTrainingStatus() + " | "
	                    + monkey.getAcquisitionLocation() + " | "
	                    + monkey.getReserved());
	        }
	    }

	    else if (listType.equalsIgnoreCase("available")) {

	        for (Dog dog : dogList) {

	            if (dog.getTrainingStatus().equalsIgnoreCase("in service")
	                    && !dog.getReserved()) {

	                System.out.println(
	                        dog.getName() + " | Dog | "
	                        + dog.getInServiceCountry());
	            }
	        }

	        for (Monkey monkey : monkeyList) {

	            if (monkey.getTrainingStatus().equalsIgnoreCase("in service")
	                    && !monkey.getReserved()) {

	                System.out.println(
	                        monkey.getName() + " | Monkey | "
	                        + monkey.getInServiceCountry());
	            }
	       }
	   }
}
	
}
	
	
	
	
