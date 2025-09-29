package Circuit;

public class Main {
	public static void main(String[] args) throws InterruptedException {
		CircuitBreaker breaker = new CircuitBreaker(3, 5000); // 3 failures →OPEN, 5s timeout
		for (int i = 1; i <= 10; i++) {
			Thread.sleep(1000); // Simulate delay
			if (!breaker.allowRequest()) {

				System.out.println("Request blocked (Circuit OPEN)");
				continue;
			}
			try {
				boolean success = callExternalService();
				if (success) {
					breaker.recordSuccess();
					System.out.println("Request succeeded");
				} else {
					breaker.recordFailure();
					System.out.println("Request failed");
				}
			} catch (Exception e) {
				breaker.recordFailure();
				System.out.println("Request failed with exception");
			}
		}
	}
	private static boolean callExternalService() {
		// Simulate 40% failure rate
		return Math.random() > 0.4;
	}
}