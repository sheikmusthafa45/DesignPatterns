package Decorator;

public class CoffeeMain {
	public static void main(String[] args) {
		
	
	Coffee coffee = new WhippedCreamDecorator(
			new SugarDecorator(
			new MilkDecorator(
			new SimpleCoffee())));

			System.out.println(coffee.getDescription() + " $" + coffee.getCost());
			
			// Output: Simple coffee, Milk, Sugar, Whipped Cream $3.4

	
	}
	
}
