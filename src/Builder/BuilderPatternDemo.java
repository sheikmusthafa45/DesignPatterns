package Builder;

public class BuilderPatternDemo {
	public static void main(String[] args) {
		User user1 = new User.UserBuilder("John", "Doe")
				.age(30)
				.phone("1234567")
				.address("123 Main St")
				.build();
		System.out.println(user1);
		User user2 = new User.UserBuilder("Jane", "Smith")
				.age(25)
				.build(); // No phone or address
		System.out.println(user2);
		// This will throw an exception
		try {
			User user3 = new User.UserBuilder("Bob", "Builder")
					.age(-5) // Invalid age
					.build();
		} catch (IllegalStateException e) {
			System.out.println("Error: " + e.getMessage());
		}
	}
}
//. Expected Output
//text
//User: John, Doe, 30, 1234567, 123 Main St
//User: Jane, Smith, 25, null, null
//Error: Age can't be negative
//Key Benefits
//1. Flexible Construction: Allows construction of objects step-by-step
//2. Immutable Objects: Can create immutable objects since all attributes can be final
//3. Readable Code: Method chaining makes the code more readable
//4. Parameter Validation: Can validate parameters before object creation
//5. Multiple Representations: Same construction process can create different
//representati