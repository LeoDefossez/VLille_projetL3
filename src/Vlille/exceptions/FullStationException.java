package Vlille.exceptions;

/**
 * the exception thrown when trying to add vehicle to a full station
 */
public class FullStationException extends RuntimeException {

	/**
	 * default serial Id of the Exception
	 */
	private static final long serialVersionUID = 1L;
	
	/**
	 * Constructor for this exception.
	 * @param message The message to be sent
	 */
	public FullStationException(String message) {
		super(message);
	}
	
}
