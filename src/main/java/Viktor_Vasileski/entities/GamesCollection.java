package Viktor_Vasileski.entities;

import Viktor_Vasileski.Application;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.Scanner;

public class GamesCollection {
    private ArrayList<Game> games;

    public GamesCollection(List<Game> games) {
        this.games = new ArrayList<>(games);
    }

//    non ho usato il costruttore base perché ho usato quello con lista per poter usare le mie istanze e fare i test
//    public GamesCollection () {
//        this.games=new ArrayList<>();
//    }

    public ArrayList<Game> getGames() {
        return games;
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

    public void updateGame (int id){
        Game game = findById(id);
        if(game==null){
            System.out.println("Verrai riportato al menu principale."); //già presente l'altro messaggio di errore in funzione findbyid
        } else{
            Scanner s = new Scanner(System.in);
            System.out.println("Stai aggiornando il gioco con id "+id);
            System.out.println("Nuovo titolo (lasciare vuoto per mantenerlo invariato):");
            String newTitle=s.nextLine();
            game.setTitle(newTitle);
            System.out.println("Nuovo anno di produzione (inserire 0 per mantenerlo invariato):");
            try{
                int newYear= Integer.parseInt(s.nextLine());
                if (newYear>0){
                    game.setYear(newYear);
                }
            }catch (NumberFormatException e){
                System.out.println("Prezzo non valido, lasciato invariato");
            }
            System.out.print("Nuovo prezzo (0 per lasciare invariato): ");
            try {
                double newPrice = Double.parseDouble(s.nextLine());
                if (newPrice > 0) {
                    game.setPrice(newPrice);
                }
            } catch (NumberFormatException e) {
                System.out.println("Prezzo non valido, lasciato invariato.");
            }
            if (game instanceof Videogame){
                Videogame videogame=(Videogame) game;
                System.out.println("Nuova console (lascia vuoto per non cambiare):");
                String console = s.nextLine();
                videogame.setConsole(console);
                System.out.print("Nuova durata (0 per non cambiare): ");
                try {
                    int duration = Integer.parseInt(s.nextLine());
                    if (duration > 0) {
                        videogame.setDuration(duration);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Durata non valida, lasciata invariata.");
                }
                System.out.print("Nuovo genere (numero da 1 a 10, 0 per non cambiare): ");
                try {
                    videogame.setGenre(Application.genreSelection());
                } catch (NumberFormatException e) {
                    System.out.println("Genere non valido, lasciato invariato.");
                }
            }else if (game instanceof TabletopGame){
                TabletopGame tabletopGame = (TabletopGame) game;
                System.out.print("Nuovo numero giocatori (0 per non cambiare): ");
                try {
                    int players = Integer.parseInt(s.nextLine());
                    if (players > 0) {
                        tabletopGame.setPlayers(players);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Numero giocatori non valido, lasciato invariato.");
                }
                System.out.print("Nuova durata (0 per non cambiare): ");
                try {
                    int duration = Integer.parseInt(s.nextLine());
                    if (duration > 0) {
                        tabletopGame.setDuration(duration);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Durata non valida, lasciata invariata.");
                }
                System.out.println("Il gioco è stato aggiornato come richiesto");
            }
        }
    }
    public void showStats(List<Game> games){
        long totTabletop=games.stream().filter(game->game instanceof TabletopGame).count();
        long totVideogame=games.stream().filter(game -> game instanceof Videogame).count();
        OptionalDouble maxPrice=games.stream().mapToDouble(Game::getPrice).max();
        OptionalDouble averagePrice=games.stream().mapToDouble(Game::getPrice).average();
        System.out.println("Numero totale di giochi da tavolo: " + totTabletop);
        System.out.println("Numero totale di videogiochi: " + totVideogame);
        System.out.println("Prezzo massimo: " + maxPrice);
        System.out.println("Prezzo medio: " + averagePrice);
    }

}
