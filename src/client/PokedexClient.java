package client;

import entities.Sighting;
import java.io.*;
import java.net.Socket;

public class PokedexClient {
    private final String host;
    private final int port;

    public PokedexClient(String host, int port) {
        this.host = host;
        this.port = port;
    }

    public String addSighting(Sighting sight) {
        String cmd = "ADD|" + sight.getId() + "|" + sight.getSpecies() + "|" + sight.getX() + "|" + sight.getY();
        try (Socket s = new Socket(host, port);
             BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
             PrintWriter out = new PrintWriter(s.getOutputStream(), true)) {
            out.println(cmd);
            return in.readLine();
        } catch (IOException e) {
            System.out.println("Client error: " + e.getMessage());
            return null;
        }
    }
}