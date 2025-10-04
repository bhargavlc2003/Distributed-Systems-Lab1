package edu.distributedsystems;

import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) {
        String hostname = "127.0.0.1";
        int port = 8080;


        try (Socket socket = new Socket(hostname, port)) {
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            String message = "Hello server, client this side!!";
            System.out.println("Sending: " + message);
            out.println(message);

            String response = in.readLine();
            System.out.println("Server replied: " + response);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
