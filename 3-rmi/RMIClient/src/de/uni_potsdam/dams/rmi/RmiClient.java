package de.uni_potsdam.dams.rmi;

import java.io.IOException;
import java.net.MalformedURLException;
import java.rmi.NotBoundException;
import java.rmi.RemoteException;
import java.util.ArrayList;
import java.util.Collection;

import de.uni_potsdam.dams.subtraction.ISubtractionSession;
import de.uni_potsdam.dams.subtraction.ISubtractionSessionFactory;

/**
 * Implement the computeResult- and constructor-method of this class
 * as necessary to complete the assignment. You may also add some fields or
 * methods.
 */
public class RmiClient {
	private ISubtractionSessionFactory factory;

	public RmiClient(String host, int port) throws RemoteException, NotBoundException {
		java.rmi.registry.Registry registry = java.rmi.registry.LocateRegistry.getRegistry(host, port);

		factory = (ISubtractionSessionFactory) registry.lookup("SubtractionSessionFactory");
	}

	public int computeResult(Collection<Integer> numbers) throws RemoteException {
		ISubtractionSession session = factory.getSession();

		for (Integer number : numbers) {
			session.subtract(number);
		}

		return session.getResult();
	}

	/**
	 * This is the main program. DO NOT CHANGE THIS METHOD!
	 */
	public static void main(String[] args) throws NotBoundException, IOException {
		if (args.length != 2) {
			System.out.println("Usage: RmiClient <registryHost> <port>");
			System.exit(-1);
		}

		String host = args[0];
		int port = Integer.parseInt(args[1]);

		RmiClient client = new RmiClient(host, port);
		runTest(client);
	}

	/**
	 * This is a testing method. DO NOT CHANGE THIS METHOD!
	 */
	public static void runTest(RmiClient client) throws IOException {
		//
		System.out.println("Computing (1) ..");
		Collection<Integer> numbers1 = new ArrayList<Integer>(6);
		
		for (int i = 1; i < 6; ++i)
			numbers1.add(i);
		
		int result1 = client.computeResult(numbers1);
		System.out.println("Result 1 is " + result1);

		//
		System.out.println("Computing (2) ..");
		Collection<Integer> numbers2 = new ArrayList<Integer>(3);
		numbers2.add(5);
		numbers2.add(-3);
		numbers2.add(4);
		int result2 = client.computeResult(numbers2);
		System.out.println("Result 2 is " + result2);

		//
		System.out.println("Computing (3) ..");
		Collection<Integer> numbers3 = new ArrayList<Integer>(30);
		
		for (int i = 0; i < 30; ++i)
			numbers3.add((int) ((Math.random() * 200) - 100));
		
		int result3 = client.computeResult(numbers3);
		System.out.println("Result 3 is " + result3);
	}

}
