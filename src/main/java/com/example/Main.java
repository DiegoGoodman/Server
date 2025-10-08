package com.example;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {
    public static void main(String[] args) throws IOException {
        System.out.println("Hello world!");
        ServerSocket MyServerSocket = new ServerSocket(3000);
        Socket Mysocket = MyServerSocket.accept();
        System.out.println("Qualcuno si è collegato.");

        BufferedReader in = new BufferedReader(new InputStreamReader(Mysocket.getInputStream()));
        PrintWriter out = new PrintWriter(Mysocket.getOutputStream(), true);

        String stringaRicevuta;
        do{
            stringaRicevuta = in.readLine();
            String stringaMaiuscola = stringaRicevuta.toUpperCase();
            out.println(stringaMaiuscola);
        }while(!stringaRicevuta.equals("!"));

        MyServerSocket.close();
    }
}