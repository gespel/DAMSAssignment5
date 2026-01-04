package de.uni_potsdam.dams.subtractionImpl;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import de.uni_potsdam.dams.subtraction.ISubtractionSession;

/**
 * Notice that you are not allowed to change this class.
 */
public class SubtractionSession extends UnicastRemoteObject implements ISubtractionSession {
	private static final long serialVersionUID = 2302382972142692111L;
	
	// store the current value
	private int value;
	
	/**
	 * Create a new session with an initial value of 0
	 * @throws RemoteException
	 */
	public SubtractionSession() throws RemoteException {
		value = 0;
	}

	// subtract a value to the current product
	public void subtract(int value) throws RemoteException {
		this.value -= value;
	}

	// return the current product
	public int getResult() throws RemoteException {
		return value;
	}
	
}