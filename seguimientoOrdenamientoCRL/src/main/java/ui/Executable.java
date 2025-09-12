package ui;

import model.CrlController;
import model.Player;

import java.util.Scanner;

public class Executable {

    public static void main(String[] args) {

        CrlController crlController = new CrlController();
        Scanner sc = new Scanner(System.in);
        crlController.loadData();
        printArray(crlController.getPlayers());
        System.out.println("Ingrese los datos del jugador separados por punto y coma (\";\")," +
                "\nejemplo: AnaCR;12;5600;200;350;105;2500;35 " +
                "\n(Ingrese 0 para salir)");
        while (true) {
            if (crlController.getPlayers()[11]!=null) {
                System.out.println("Se han llenado los 12 puestos");
                break;
            }
            String playerData = sc.nextLine();
            if (playerData.equals("0")) {
                break;
            }
            crlController.addPlayer(crlController.stringToPlayer(playerData));
            //si no se escapó del bucle o todavía hay jugadores, se registra el jugador ingresado.
        }

        crlController.saveData();
    }

    public static void printArray(Player[] players){
        for(Player p : players){
            System.out.println(p);
            if (p == null){
                break;
            }
        }
    }
}
