package de.uni_potsdam.dams.subtraction;

import java.rmi.Remote;
import java.rmi.RemoteException;

/**
 * Notice that you are not allowed to change this class.
 */
public interface ISubtractionSessionFactory extends Remote {

	// create a new multiplication session
	public ISubtractionSession getSession() throws RemoteException;
	
}