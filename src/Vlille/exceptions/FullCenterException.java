package Vlille.exceptions;

/**
 * the exception thrown when trying to add vehicle to a center can't accept more vehicle
 */
public class FullCenterException extends RuntimeException {
	/**
	 * default serial Id of the Exception
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Constructor for this exception.
	 * @param message The message to be sent
	 */
	public FullCenterException(String message) {
		super(message);
	}
}