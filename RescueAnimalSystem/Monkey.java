/**
 * The Monkey class inherits from RescueAnimal and represents
 * rescue monkeys in the animal tracking system. This class
 * includes monkey-specific attributes and methods required
 * for storing and accessing monkey information.
 */
public class Monkey extends RescueAnimal {

	// Monkey-specific attributes
	private String tailLength;
	private String height;
	private String bodyLength;
	private String species;

	// Default constructor
	public Monkey() {
	}

	// Full constructor with all animal and monkey attributes
	public Monkey(String name, String species, String gender,
			String age, String weight, String acquisitionDate,
			String acquisitionCountry, String trainingStatus,
			boolean reserved, String inServiceCountry,
			String tailLength, String height, String bodyLength) {

		setName(name);
		setSpecies(species);
		setGender(gender);
		setAge(age);
		setWeight(weight);
		setAcquisitionDate(acquisitionDate);
		setAcquisitionLocation(acquisitionCountry);
		setTrainingStatus(trainingStatus);
		setReserved(reserved);
		setInServiceCountry(inServiceCountry);
		setAnimalType("monkey"); // This line ensures animalType is set.

		setTailLength(tailLength);
		setHeight(height);
		setBodyLength(bodyLength);
		
	}

	// Getters and setters
	public String getTailLength() {
		return tailLength;
	}

	public void setTailLength(String tailLength) {
		this.tailLength = tailLength;
	}

	public String getHeight() {
		return height;
	}

	public void setHeight(String height) {
		this.height = height;
	}

	public String getBodyLength() {
		return bodyLength;
	}

	public void setBodyLength(String bodyLength) {
		this.bodyLength = bodyLength;
	}

	public String getSpecies() {
		return species;
	}

	public void setSpecies(String species) {
		this.species = species;
	}
}
