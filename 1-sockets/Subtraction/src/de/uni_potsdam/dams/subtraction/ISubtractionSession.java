package de.uni_potsdam.dams.subtraction;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Notice that you are not allowed to change this class.
 */
public interface ISubtractionSession extends Remote {

	// subtract a value from the current product
	public void subtract(int value) throws RemoteException;
	
	// return the current result
	public int getResult() throws RemoteException;
	
}
