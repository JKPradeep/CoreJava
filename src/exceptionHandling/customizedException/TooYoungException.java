package exceptionHandling.customizedException;

public class TooYoungException extends RuntimeException {
	
	/**
	 * 
	 */
	private static final long serialVersionUID = -3732180630686433767L;

	/**
	 * 
	 */

	TooYoungException(String msg)
	{
		super(msg);
	}
	

}
