package de.uni_potsdam.dams.subtractionImpl;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import de.uni_potsdam.dams.subtraction.ISubtractionSession;

/**
 * Notice that you are not allowed to change this class.
 */
public class SubtractionSession extends UnicastRemoteObject implements ISubtractionSession {
	private static final long serialVersionUID = -3473539673278515008L;
	
	// store the current result
	private int result;
	
	/**
	 * Create a new session with an initial result of 0.
	 * 
	 * @throws RemoteException
	 */
	public SubtractionSession() throws RemoteException {
		result = 0;
	}

	// subtract a value to the current product
	public void subtract(int value) throws RemoteException {
		result -= value;
	}

	// return the current result
	public int getResult() throws RemoteException {
		return result;
	}

}
