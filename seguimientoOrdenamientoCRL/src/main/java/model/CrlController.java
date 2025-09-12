package model;

import java.io.*;
import java.util.ArrayList;

public class CrlController {

    private ArrayList<Player> players = new ArrayList<>();

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public CrlController() {

    }

    public void addPlayer(Player p){
        players.add(p);
    }

    public Player stringToPlayer(String playerData){
        String[] data = playerData.split(";");
        if (data.length != 8) {
            throw new IllegalArgumentException("Invalid data format");
        }
        String name  = data[0];
        int kingLevel = Integer.parseInt(data[1]);
        int trophies = Integer.parseInt(data[2]);
        int coins = Integer.parseInt(data[3]);
        int crowns = Integer.parseInt(data[4]);
        int cards = Integer.parseInt(data[5]);
        int wins = Integer.parseInt(data[6]);
        int tournamentWins = Integer.parseInt(data[7]);

        return new Player(name, kingLevel, trophies, coins, crowns, cards, wins, tournamentWins);
    }

    public void setPlayers(ArrayList<Player> players) {
        this.players = players;
    }

    /**
     * loadData: carga la info del archivo de texto "playersDataSet.txt" y, pasando por cada línea, transforma cada
     * objeto a una instancia que se guarda en un arrayList que luego se convierte en array.
     * @return array de los datos que se cargaron.
     */
    public void loadData () {


        File dataSet = new File("data\\playersDataSet.txt");

        try{
            BufferedReader br = new BufferedReader(new FileReader(dataSet));
            String line;

            while ((line = br.readLine()) != null) {
                players.add(stringToPlayer(line));
            }
            br.close();
        } catch (IOException e) {
            throw  new RuntimeException("Error en la carga de datos");
        }
    }



    public void saveData(){
        File dataSet = new File("data\\playersDataSet.txt");
        try{
            BufferedWriter bw = new BufferedWriter(new FileWriter(dataSet));

            for (Player player : players) {
                bw.write(player.toDataFormat());
                bw.newLine();
            }
            bw.flush();
            bw.close();

        } catch (IOException e) {
            throw new RuntimeException("Error en el guardado de datos");
        }
    }
}
