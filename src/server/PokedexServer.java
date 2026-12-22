package server;

import entities.Sighting;
import java.io.*;
import java.net.*;
import java.util.*;

public class PokedexServer {
    private static final List<Sighting> list = Collections.synchronizedList(new ArrayList<>());

    public static void main(String[] args) {
        System.out.println("PokedexServer started.");

        try (ServerSocket server = new ServerSocket(4711)) {
            while (true) {
                Socket s = server.accept();
                System.out.println("Accepted connection from " + s.getInetAddress().getHostName() + ".");
                new Thread(() -> handle(s)).start();
            }
        } catch (IOException e) {
            System.out.println("Server error: " + e.getMessage());
        }
    }

    private static void handle(Socket s) {
        try (Socket socket = s;
            BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(), true)) {
            String line;
            while ((line = in.readLine()) != null) {
                if (line.equals("GET")) {
                    out.println(list.size());
                } else if (line.startsWith("ADD|")) {
                    String[] p = line.split("\\|");
                    try {
                        list.add(new Sighting(p[1], p[2], Integer.parseInt(p[3]), Integer.parseInt(p[4])));
                        out.println("OK");
                    } catch (Exception e) {
                        out.println("ERR");
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Client disconnected: " + e.getMessage());
        }
    }
}