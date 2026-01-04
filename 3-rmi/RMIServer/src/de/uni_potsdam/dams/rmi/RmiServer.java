package de.uni_potsdam.dams.rmi;

import java.rmi.AlreadyBoundException;
import java.rmi.RemoteException;
import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

import de.uni_potsdam.dams.subtraction.ISubtractionSessionFactory;
import de.uni_potsdam.dams.subtractionImpl.SubtractionSessionFactory;

/**
 * Implement the main-method of this class to complete the assignment.
 * You may also add some fields or methods.
 */
public class RmiServer {

	/**
	 * @param args
	 */
	public static void main(String[] args) throws RemoteException {
		try {
			int port = 1099;
			Registry registry = LocateRegistry.createRegistry(port);

			ISubtractionSessionFactory factory = new SubtractionSessionFactory();

			registry.bind("SubtractionSessionFactory", factory);

			System.out.println("SubtractionSessionFactory server is running on port " + port);
		} catch (AlreadyBoundException e) {
			System.err.println("Factory already bound: " + e.getMessage());
			e.printStackTrace();
		}
	}

}
