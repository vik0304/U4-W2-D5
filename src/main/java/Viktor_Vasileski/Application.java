package Viktor_Vasileski;

import Viktor_Vasileski.entities.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Application {
    static Scanner s = new Scanner(System.in);
    static GamesCollection gamesCollection = new GamesCollection(fakeInstances());

    public static void main(String[] args) {
        mainMenu();
        s.close();
    }

    public static void mainMenu(){
        int option;
        boolean isWorking= true;

        while (isWorking){
            System.out.println("Benvenuto scegli opzione desideri: (seleziona inserendo numero e premendo invio) ");
            System.out.println("1- Aggiungi un elemento alla collezione");
            System.out.println("2- Ricerca tramite id");
            System.out.println("3- Ricerca tramite prezzo (minore di)");
            System.out.println("4- Ricerca tramite numero di giocatori (solo per giochi da tavolo)");
            System.out.println("5- Rimozione di un elemento dato un codice ID");
            System.out.println("6- Aggiornamento di un elemento esistente dato l'ID");
            System.out.println("7- Visualizza statistiche della collezione");
            System.out.println("0- exit ");
                try{
                option = Integer.parseInt(s.nextLine());
                switch (option) {
                    case 0:
                        isWorking = false;
                        break;
                    case 1:
                        Game game = addNewGameScanner();
                        if (game == null) {
                            break;
                        }
                        gamesCollection.addGame(game);
                        break;
                    case 2:
                        System.out.println("Inserire ID");
                        try {
                            int id = Integer.parseInt(s.nextLine());
                            Game gameById = gamesCollection.findById(id);
                            if (gameById == null) {
                                break;
                            }
                            System.out.println(gameById);
                        } catch (NumberFormatException e) {
                            System.out.println("Errore: devi inserire un numero intero valido per l'ID.");
                        }
                        break;
                    case 3:
                        System.out.println("Inserire un prezzo");
                        try {
                            double price = Double.parseDouble(s.nextLine());
                            List<Game> gamesByPrice = gamesCollection.gamesSearchByPrice(price);
                            if (!gamesByPrice.isEmpty()) {
                                System.out.println(gamesByPrice);
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Errore: devi inserire un valore numerico valido per il prezzo.");
                        }
                        break;
                    case 4:
                        System.out.println("Inserire un numero di giocatori");
                        try {
                            int players = Integer.parseInt(s.nextLine());
                            List<TabletopGame> gamesByPlayers = gamesCollection.gamesSearchByPlayers(players);
                            if (!gamesByPlayers.isEmpty()) {
                                System.out.println(gamesByPlayers);
                            }
                        } catch (NumberFormatException e) {
                            System.out.println("Errore: devi inserire un numero intero valido per il numero di giocatori.");
                        }
                        break;
                    case 5:
                        System.out.println("Inserire l'id del gioco che si vuole rimuovere dalla collezione");
                        try {
                            int idToRemove = Integer.parseInt(s.nextLine());
                            gamesCollection.removeById(idToRemove);
                        } catch (NumberFormatException e) {
                            System.out.println("Errore: devi inserire un numero intero valido per l'ID.");
                        }
                        break;
                    case 6:
                        System.out.println("Inserire l'id del gioco che si vuole aggiornare nella collezione");
                        try {
                            int idToUpdate = Integer.parseInt(s.nextLine());
                            gamesCollection.updateGame(idToUpdate);
                        } catch (NumberFormatException e) {
                            System.out.println("Errore: devi inserire un numero intero valido per l'ID.");
                        }
                        break;
                    case 7:
                        gamesCollection.showStats(gamesCollection.getGames());
                        break;
                    default:
                        isWorking = true;
                        break;
                }
                }catch(NumberFormatException e){
                    System.out.println("Errore: devi inserire un numero intero positivo.");
            }
        }
    }

    public static Game addNewGameScanner () {
        System.out.println("Vorresti inserire un videogioco (1) o un gioco da tavolo (2): (qualsiasi altro carattere/numero per uscire)");
        int selected = Integer.parseInt(s.nextLine());
        if (selected==1){
            System.out.println("Inserire ID");
            int id= Integer.parseInt(s.nextLine());
            System.out.println("Inserire titolo");
            String title= s.nextLine();
            System.out.println("Inserire anno di produzione");
            int year = Integer.parseInt(s.nextLine());
            System.out.println("Inserire prezzo");
            double price= Double.parseDouble(s.nextLine());
            System.out.println("Inserire console");
            String console= s.nextLine();
            System.out.println("Inserire durata");
            int duration= Integer.parseInt(s.nextLine());
            Genre selectedGenre= genreSelection();
            return new Videogame(id, title, year, price, console, duration, selectedGenre);
        } else if (selected==2){
            System.out.println("Inserire ID");
            int id= Integer.parseInt(s.nextLine());
            System.out.println("Inserire titolo");
            String title= s.nextLine();
            System.out.println("Inserire anno di produzione");
            int year = Integer.parseInt(s.nextLine());
            System.out.println("Inserire prezzo");
            double price= Double.parseDouble(s.nextLine());
            System.out.println("Inserire numero di giocatori");
            int players= Integer.parseInt(s.nextLine());
            System.out.println("Inserire durata");
            int duration= Integer.parseInt(s.nextLine());
            return new TabletopGame(id, title, year, price, players, duration);
        } else {
            System.out.println("Hai selezionato 0 o inserito un valore non valido, verrai riportato al menu iniziale");
            return null;
        }
    }

    public static Genre genreSelection(){
        System.out.println("Selezionare il genere:");
        System.out.println("1- Azione");
        System.out.println("2- Avventura");
        System.out.println("3- GDR");
        System.out.println("4- Simulazione");
        System.out.println("5- Strategia");
        System.out.println("6- Puzzle");
        System.out.println("7- Sport");
        System.out.println("8- Corse");
        System.out.println("9- Picchiaduro");
        System.out.println("10- shooter");
        int n= Integer.parseInt(s.nextLine());
        switch (n){
            case 1:
                return Genre.AZIONE;
            case 2:
                return Genre.AVVENTURA;
            case 3:
                return Genre.GDR;
            case 4:
                return Genre.SIMULAZIONE;
            case 5:
                return Genre.STRATEGIA;
            case 6:
                return Genre.PUZZLE;
            case 7:
                return Genre.SPORT;
            case 8:
                return Genre.CORSE;
            case 9:
                return Genre.PICCHIADURO;
            case 10:
                return Genre.SHOOTER;
            default:
                return Genre.UNDEFINED;
        }
    }


//    generazione array lista di giochi per testare i metodi con filter ecc. (istanze create con chatgpt)
    public static List<Game> fakeInstances() {
        List<Game> games = new ArrayList<>();
        games.add(new TabletopGame(1, "Catan", 1995, 35.50, 3, 90));
        games.add(new TabletopGame(2, "Ticket to Ride", 2004, 40.00, 5, 60));
        games.add(new TabletopGame(3, "Carcassonne", 2000, 30.00, 4, 45));
        games.add(new TabletopGame(4, "Pandemic", 2008, 42.00, 4, 60));
        games.add(new TabletopGame(5, "7 Wonders", 2010, 38.00, 7, 30));
        games.add(new TabletopGame(6, "Terraforming Mars", 2016, 70.00, 5, 120));
        games.add(new TabletopGame(7, "Gloomhaven", 2017, 120.00, 4, 180));
        games.add(new Videogame(101, "God of War", 2018, 60.00, "PS4", 50, Genre.AZIONE));
        games.add(new Videogame(102, "Devil May Cry 5", 2019, 55.00, "PS4", 40, Genre.AZIONE));
        games.add(new Videogame(103, "Doom Eternal", 2020, 70.00, "PC", 35, Genre.AZIONE));
        games.add(new Videogame(201, "The Legend of Zelda: BOTW", 2017, 60.00, "Switch", 100, Genre.AVVENTURA));
        games.add(new Videogame(202, "Uncharted 4", 2016, 50.00, "PS4", 30, Genre.AVVENTURA));
        games.add(new Videogame(203, "Horizon Zero Dawn", 2017, 60.00, "PS4", 60, Genre.AVVENTURA));
        games.add(new Videogame(301, "The Witcher 3", 2015, 40.00, "PC", 120, Genre.GDR));
        games.add(new Videogame(302, "Skyrim", 2011, 30.00, "PC", 150, Genre.GDR));
        games.add(new Videogame(303, "Dragon Age: Inquisition", 2014, 45.00, "PS4", 80, Genre.GDR));
        games.add(new Videogame(401, "The Sims 4", 2014, 40.00, "PC", 100, Genre.SIMULAZIONE));
        games.add(new Videogame(402, "Cities: Skylines", 2015, 30.00, "PC", 200, Genre.SIMULAZIONE));
        games.add(new Videogame(403, "Flight Simulator 2020", 2020, 60.00, "PC", 300, Genre.SIMULAZIONE));
        games.add(new Videogame(501, "Civilization VI", 2016, 50.00, "PC", 120, Genre.STRATEGIA));
        games.add(new Videogame(502, "StarCraft II", 2010, 30.00, "PC", 80, Genre.STRATEGIA));
        games.add(new Videogame(503, "Age of Empires IV", 2021, 60.00, "PC", 100, Genre.STRATEGIA));
        games.add(new Videogame(601, "Tetris Effect", 2018, 25.00, "PC", 50, Genre.PUZZLE));
        games.add(new Videogame(602, "Portal 2", 2011, 20.00, "PC", 30, Genre.PUZZLE));
        games.add(new Videogame(603, "The Witness", 2016, 35.00, "PC", 40, Genre.PUZZLE));
        games.add(new Videogame(701, "FIFA 23", 2022, 60.00, "PS5", 40, Genre.SPORT));
        games.add(new Videogame(702, "NBA 2K23", 2022, 60.00, "PS5", 35, Genre.SPORT));
        games.add(new Videogame(703, "Madden NFL 23", 2022, 55.00, "PS5", 30, Genre.SPORT));
        games.add(new Videogame(801, "Forza Horizon 5", 2021, 70.00, "Xbox", 50, Genre.CORSE));
        games.add(new Videogame(802, "Gran Turismo 7", 2022, 60.00, "PS5", 40, Genre.CORSE));
        games.add(new Videogame(803, "F1 23", 2023, 65.00, "PC", 45, Genre.CORSE));
        games.add(new Videogame(901, "Street Fighter V", 2016, 40.00, "PS4", 25, Genre.PICCHIADURO));
        games.add(new Videogame(902, "Tekken 7", 2015, 45.00, "PS4", 30, Genre.PICCHIADURO));
        games.add(new Videogame(903, "Mortal Kombat 11", 2019, 60.00, "PS4", 35, Genre.PICCHIADURO));
        games.add(new Videogame(1001, "Call of Duty: Modern Warfare", 2019, 60.00, "PC", 40, Genre.SHOOTER));
        games.add(new Videogame(1002, "Battlefield V", 2018, 50.00, "PC", 35, Genre.SHOOTER));
        games.add(new Videogame(1003, "Overwatch", 2016, 40.00, "PC", 30, Genre.SHOOTER));
        return games;
    }
}
