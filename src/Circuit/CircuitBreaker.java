package Circuit;

public class CircuitBreaker {
	private enum State { CLOSED, OPEN, HALF_OPEN }
	private State state = State.CLOSED;
	private final int failureThreshold;
	private final long resetTimeout;
	private int failureCount = 0;
	private long lastFailureTime;
	public CircuitBreaker(int failureThreshold, long resetTimeout) {
		this.failureThreshold = failureThreshold;
		this.resetTimeout = resetTimeout;
	}
	public void recordSuccess() {

		state = State.CLOSED;
		failureCount = 0;
		System.out.println("Circuit Breaker: Reset to CLOSED");
	}
	public void recordFailure() {
		failureCount++;
		if (failureCount >= failureThreshold) {
			state = State.OPEN;
			lastFailureTime = System.currentTimeMillis();
			System.out.println("Circuit Breaker: Tripped to OPEN");
		}
	}
	public boolean allowRequest() {
		if (state == State.OPEN) {
			long now = System.currentTimeMillis();
			if (now - lastFailureTime > resetTimeout) {
				state = State.HALF_OPEN;
				System.out.println("Circuit Breaker: Trying HALF_OPEN");
				return true;
			}
			return false;
		}
		return true;
	}
	public State getState() {
		return state;
	}
}