package exceptionHandling.customizedException;

public class TooOldException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -8332837921864007513L;

	/**
	 * 
	 */

	TooOldException(String msg)
	{
		super(msg);
	}
	

}
