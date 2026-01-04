package de.uni_potsdam.dams.socketServer;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

/**
 * Extend the main-method of this class as necessary to complete the assignment.
 */
public class SocketServer {

	/**
	 * @param args
	 *            Command line arguments
	 */
	public static void main(String[] args) throws IOException {

		int listenPort = Integer.parseInt(args[0]);

		ServerSocket serverSocket = new ServerSocket(listenPort);
		System.out.println("Server is listening on port " + listenPort);

		while (true) {
			// Accept client connection
			Socket clientSocket = serverSocket.accept();
			System.out.println("New client connected: " + clientSocket.getInetAddress());

			// Create and start a new thread for this client session
			SubtractionSessionThread sessionThread = new SubtractionSessionThread(clientSocket);
			Thread thread = new Thread(sessionThread);
			thread.start();
		}
	}
}
