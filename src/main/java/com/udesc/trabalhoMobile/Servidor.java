package com.udesc.trabalhoMobile;

import java.io.IOException;
import java.net.ServerSocket;
import java.util.Scanner;

public class Servidor {
    public static void main(String[] args) throws IOException {
        var srv = new ServerSocket(12345);
        System.out.println("Servidor iniciado na 12345!");

        var socket = srv.accept();
        System.out.println("Conexão estabelecida!");

        System.out.println("Cliente " + socket.getInetAddress().getHostAddress());
        var saida = new Scanner(socket.getInputStream());
        while (saida.hasNextLine()) {
            System.out.println(saida.nextLine());
        }
        saida.close();
        srv.close();
        socket.close();
    }
}
