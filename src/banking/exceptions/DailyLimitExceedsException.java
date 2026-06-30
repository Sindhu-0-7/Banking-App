package banking.exceptions;

public class DailyLimitExceedsException extends Exception {
	
	public DailyLimitExceedsException(String msg) {
		super(msg);
	}
}
