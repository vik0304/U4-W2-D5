package Viktor_Vasileski.entities;

import java.rmi.server.ExportException;
import java.util.ArrayList;
import java.util.List;

public class GamesCollection {
    private ArrayList<Game> games;

    public GamesCollection () {
        this.games=new ArrayList<>();
    }

    public void addGame(Game game){
        try {
            for (Game g : games) {
                if (game.getId() == g.getId()) {
                    throw new Exception("Il gioco con id " + game.getId() + " è già stato inserito nella collezione.");
                }
            }
            games.add(game);
        } catch(Exception e){
            System.out.println("Errore: "+e.getMessage());
        }
    }

    public Game findById (int id){
        try{
            for (Game g : games) {
                if (id==g.getId()){
                    return g;
                }
            }
            throw new Exception("L'id inserito non è valido oppure non è presente nella collezione.");
        } catch (Exception e) {
            System.out.println("Errore: "+e.getMessage());
            return null;
        }
    }

    public List<Game> gamesSearchByPrice(double priceSelected){
        try{
            if (games.size()>0){
                List<Game> searchResult = games.stream().filter(game -> game.getPrice()<priceSelected).toList();
                return searchResult;
            }
            throw new Exception("Non sono presenti giochi nel catalogo oppure hai inserito un valore di prezzo non valido.");
    } catch (Exception e){
            System.out.println("Errore "+e.getMessage());
            return new ArrayList<>();
        }
    }

    public List<TabletopGame> gamesSearchByPlayers(int numberPlayers){
        try{
            if (games.size()>0 && numberPlayers>=2 && numberPlayers<=10){
                List<TabletopGame> searchResult = games.stream().filter(game -> game instanceof TabletopGame).map(game -> (TabletopGame) game).filter(tabletopGame -> tabletopGame.getPlayers() == numberPlayers).toList();
                return searchResult;
            }
            throw new Exception("Non sono presenti giochi per il numero di giocatori selezionato oppure è stato inserito un numero non valido");
        } catch (Exception e){
            System.out.println("Errore: "+e.getMessage());
            return new ArrayList<>();
        }
    }

    public void removeById (int id){
        try {
            if (games.removeIf(game -> game.getId() == id)) {
                System.out.println("Il gioco è stato rimosso");
            }else {
                throw new Exception("Non è presente alcun gioco con questo id oppure l'id inserito non è valido");
            }
        } catch (Exception e){
            System.out.println("Errore: "+e.getMessage());
        }
    }
}
