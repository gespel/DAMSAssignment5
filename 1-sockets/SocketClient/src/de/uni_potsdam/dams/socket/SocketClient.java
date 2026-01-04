package de.uni_potsdam.dams.socket;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.Collection;

/**
 * Implement the computeProduct- and constructor-method of this class
 * as necessary to complete the assignment. You may also add some fields or
 * methods.
 */
public class SocketClient {
	private String server;
	private int port;
	private Socket socket;
	private BufferedReader in;
	private PrintWriter out;

	public SocketClient(String server, short port) throws IOException {
		this.server = server;
		this.port = port;

		socket = new Socket(this.server, this.port);
		in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
		out = new PrintWriter(socket.getOutputStream(), true);

		String ready = in.readLine();
		if (ready == null || !ready.equalsIgnoreCase("READY")) {
			throw new IOException("Server did not send READY message. Received: " + ready);
		}
	}

	public int compute(Collection<Integer> numbers) throws IOException, SubtractionErrorException {
		for (Integer number : numbers) {
			out.println(number);

			String response = in.readLine();
			if (response == null) {
				throw new IOException("Connection closed by server");
			}

			if (response.toUpperCase().startsWith("ERR")) {
				throw new SubtractionErrorException("Server reported error for request: " + number + ". Response: " + response);
			}

			if (!response.toUpperCase().startsWith("OK")) {
				throw new SubtractionErrorException("Unexpected response from server: " + response);
			}
		}

		out.println("SUB");

		String response = in.readLine();
		if (response == null) {
			throw new IOException("Connection closed by server");
		}

		if (response.toUpperCase().startsWith("ERR")) {
			throw new SubtractionErrorException("Server reported error for SUB request. Response: " + response);
		}

		if (!response.toUpperCase().startsWith("OK")) {
			throw new SubtractionErrorException("Unexpected response from server: " + response);
		}

		String[] parts = response.split("\\s+");
		if (parts.length != 3) {
			throw new SubtractionErrorException("Invalid response format: " + response);
		}

		try {
			return Integer.parseInt(parts[2]);
		} catch (NumberFormatException e) {
			throw new SubtractionErrorException("Could not parse result from response: " + response, e);
		}
	}

	/**
	 * This is the main program. DO NOT CHANGE THIS METHOD!
	 */
	public static void main(String[] argv) throws Exception {
		if (argv.length != 2) {
			System.err.println("Usage: ClientMain <serverIP> <serverPort>");
			System.exit(-1);
		}
		
		short port = Short.parseShort(argv[1]);
		System.out.println("Starting SocketClient on " + argv[0] + ":" + port);
		SocketClient client = new SocketClient(argv[0], port);

		runTest(client);
	}
	
	/**
	 * This is a testing method. DO NOT CHANGE THIS METHOD!
	 */
	public static void runTest(SocketClient client) throws IOException {
		//
		try {
			System.out.println("Computing (1) ..");
			Collection<Integer> numbers1 = new ArrayList<Integer>(6);
			
			for (int i = 1; i < 6; ++i) {
				numbers1.add(i);
			}
			
			int result1 = client.compute(numbers1);
			System.out.println("Result 1 is " + result1);
		} catch (SubtractionErrorException e) {
			System.err.println("Error during subtraction 1.");
			e.printStackTrace();
		}

		//
		try {
			System.out.println("Computing (2) ..");
			Collection<Integer> numbers2 = new ArrayList<Integer>(3);
			numbers2.add(5);
			numbers2.add(-3);
			numbers2.add(4);
			int result2 = client.compute(numbers2);
			System.out.println("Result 2 is " + result2);
		} catch (SubtractionErrorException e) {
			System.err.println("Error during subtraction 2.");
			e.printStackTrace();
		}

		//
		try {
			System.out.println("Computing (3) ..");
			Collection<Integer> numbers3 = new ArrayList<Integer>(25);
			
			for (int i = 0; i < 25; ++i) {
				numbers3.add((int) ((Math.random() * 200) - 100));
			}
			
			int result3 = client.compute(numbers3);
			System.out.println("Result 3 is " + result3);
		} catch (SubtractionErrorException e) {
			System.err.println("Error during subtraction 3.");
			e.printStackTrace();
		}
	}

}
