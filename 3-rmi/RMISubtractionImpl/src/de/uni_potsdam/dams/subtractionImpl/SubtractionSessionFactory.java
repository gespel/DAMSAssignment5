package de.uni_potsdam.dams.subtractionImpl;

import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

import de.uni_potsdam.dams.subtraction.ISubtractionSession;
import de.uni_potsdam.dams.subtraction.ISubtractionSessionFactory;


/**
 * Change this class (implementation/signature/...) as necessary to complete the assignment.
 * You may also add some fields or methods.
 */
public class SubtractionSessionFactory extends UnicastRemoteObject implements ISubtractionSessionFactory {


	public SubtractionSessionFactory() throws RemoteException {
	}

	@Override
	public ISubtractionSession getSession() throws RemoteException {
		return new SubtractionSession();
	}
}