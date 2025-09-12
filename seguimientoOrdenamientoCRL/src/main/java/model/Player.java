package model;

import customExceptions.invalidKingLevelException;

public class Player {
    private String name;
    private int kingLevel;
    private int trophies;
    private int coins;
    private int crowns;
    private int cards;
    private int wins;
    private int tournamentWins;

    public Player(String name, int kingLevel, int trophies, int coins, int crowns, int cards, int wins, int tournamentWins) {
        this.name = name;
        this.kingLevel = kingLevel;
        this.trophies = trophies;
        this.coins = coins;
        this.crowns = crowns;
        this.cards = cards;
        this.wins = wins;
        this.tournamentWins = tournamentWins;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getKingLevel() {
        return kingLevel;
    }

    public void setKingLevel(int kingLevel) {
        if (kingLevel < 0 || kingLevel > 15) {
            throw new invalidKingLevelException();
        }
        this.kingLevel = kingLevel;
    }

    public int getTrophies() {
        return trophies;
    }

    public void setTrophies(int trophies) {
        if (trophies < 0 || trophies > 15) {
            throw new invalidKingLevelException();
        }
        this.trophies = trophies;
    }

    public int getCoins() {
        return coins;
    }

    public void setCoins(int coins) {
        this.coins = coins;
    }

    public int getCrowns() {
        return crowns;
    }

    public void setCrowns(int crowns) {
        this.crowns = crowns;
    }

    public int getCards() {
        return cards;
    }

    public void setCards(int cards) {
        this.cards = cards;
    }

    public int getWins() {
        return wins;
    }

    public void setWins(int wins) {
        this.wins = wins;
    }

    public int getTournamentWins() {
        return tournamentWins;
    }

    public void setTournamentWins(int tournamentWins) {
        this.tournamentWins = tournamentWins;
    }

    @Override
    public String toString() {
        return name+"-"+kingLevel+"-"+trophies+"-"+coins+"-"+crowns+"-"+cards+"-"+wins+"-"+tournamentWins;
    }
    public String toDataFormat() {
        return name+";"+kingLevel+";"+trophies+";"+coins+";"+crowns+";"+cards+";"+wins+";"+tournamentWins;
    }
}
