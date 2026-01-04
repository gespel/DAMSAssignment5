package de.uni_potsdam.dams.socket;

/**
 * This exception indicates that an error occurred during multiplication.
 * Notice that you are not allowed to change this class.
 */
public class SubtractionErrorException extends Exception {
	private static final long serialVersionUID = 2421928173044655509L;
	
	public SubtractionErrorException(String arg0) {
		super(arg0);
	}

	public SubtractionErrorException() {
		super();
	}

	public SubtractionErrorException(String arg0, Throwable arg1) {
		super(arg0, arg1);
	}

	public SubtractionErrorException(Throwable arg0) {
		super(arg0);
	}

}
