package com.udesc.trabalhoMobile;

import java.io.IOException;
import java.io.PrintStream;
import java.net.Socket;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) throws IOException {
        var socket = new Socket("10.20.180.111", 12345);
        System.out.println("Cliente conectado!");

        var teclado = new Scanner(System.in);
        var saida = new PrintStream(socket.getOutputStream());
        while (teclado.hasNextLine()) {
            saida.println(teclado.nextLine());
        }
        saida.close();
        teclado.close();
        socket.close();
    }
}
