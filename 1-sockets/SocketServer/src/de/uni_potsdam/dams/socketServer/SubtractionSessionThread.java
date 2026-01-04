package de.uni_potsdam.dams.socketServer;

import de.uni_potsdam.dams.subtractionImpl.SubtractionSession;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.rmi.RemoteException;

public class SubtractionSessionThread implements Runnable {

	private Socket socket;
	private SubtractionSession session;

	public SubtractionSessionThread(Socket s) {
		this.socket = s;
		try {
			this.session = new SubtractionSession();
		} catch (RemoteException e) {
			System.err.println("Error creating SubtractionSession: " + e.getMessage());
		}
	}


	@Override
	public void run() {
		try (
			BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
			PrintWriter out = new PrintWriter(socket.getOutputStream(), true)
		) {
			out.println("READY");

			String line;
			while ((line = in.readLine()) != null) {
				processLine(line, out);
			}

		} catch (IOException e) {
			System.err.println("Error in client session: " + e.getMessage());
		} finally {
			try {
				socket.close();
				System.out.println("Client disconnected: " + socket.getInetAddress());
			} catch (IOException e) {
				System.err.println("Error closing socket: " + e.getMessage());
			}
		}
	}

	private void processLine(String line, PrintWriter out) {
		String[] tokens = line.trim().split("\\s+");

		for (String token : tokens) {
			if (token.isEmpty()) {
				continue;
			}

			processRequest(token, out);
		}
	}

	private void processRequest(String request, PrintWriter out) {
		if (request.equalsIgnoreCase("SUB")) {
			try {
				int result = session.getResult();
				out.println("OK " + request + " " + result);
			} catch (RemoteException e) {
				out.println("ERR " + request);
			}
		} else {
			try {
				int value = Integer.parseInt(request);
				session.subtract(value);
				out.println("OK " + request);
			} catch (NumberFormatException e) {
				out.println("ERR " + request);
			} catch (RemoteException e) {
				out.println("ERR " + request);
			}
		}
	}
}
