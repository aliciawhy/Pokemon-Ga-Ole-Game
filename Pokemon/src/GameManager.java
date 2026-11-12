import java.util.ArrayList;
import java.util.HashMap;
import java.util.Scanner;

class GameManager {
	private HashMap<String, Player> players;
	private Scanner scanner;
	private Player currentPlayer;
	
	public GameManager() {
		players = loadPlayerFromFile();
		scanner = new Scanner(System.in);
	}
	private HashMap<String, Player> loadPlayerFromFile() {
		return FileManager.loadPlayer();
	}
	public void startGame() {
		System.out.println("Welcome to Pokemon Ole Ole Game!");
		
		while (true) {
			showMainMenu();
		}
	}
	
	private void showMainMenu() {
		System.out.println("\n=== MAIN MENU ===");
		System.out.println("1. Create New Account");
		System.out.println("2. Login to Existing Account");
		System.out.println("3. Exit");
		System.out.println("Choose option: ");
		
		int choice = scanner.nextInt();
		scanner.nextLine();
		
		switch (choice) {
		    case 1:
		    	createNewAccount();
		    	break;
		    case 2:
		    	loginAccount();
		    	break;
		    case 3:
		    	exitGame();
		    	break;
		    default:
		    	System.out.println("Invalid choice!");
		}
	}
	
	private void exitGame() {
        FileManager.savedPlayers(players);
        System.out.println("See you next time :D ");
        scanner.close();
        System.exit(0);
        }
	
	private void createNewAccount() {
		System.out.print("Enter username: ");
		String username = scanner.nextLine();
		
		if (players.containsKey(username)) {
			System.out.println("Username already exists!!");
			return;
		}
		
		Player newPlayer = new Player(username);
		
		System.out.println("\nChoose your starter Pokemon: ");
		System.out.println("1. Charmander (Fire)");
		System.out.println("2. Squirtle (Water)");
		System.out.println("3. Bulbasaur (Grass)");
		System.out.println("Choose: ");
		
		int choice = scanner.nextInt();
		Pokemon starter = PokemonFactory.createStarterPokemon(choice);
		newPlayer.addPokemon(starter);
		
		players.put(username, newPlayer);
		currentPlayer = newPlayer;
		
		System.out.println("Account created!! You got " + starter.getName() + "!");
		showPlayerMenu();
	}
	private void loginAccount() {
		System.out.print("Enter username: ");
		String usrname = scanner.nextLine();
		
		if (players.containsKey(usrname)) {
			currentPlayer = players.get(usrname);
			System.out.println("Welcome back, " + usrname + "!");
			showPlayerMenu();
		} else {
			System.out.println("Account not found!");
		}
	}
	private void showPlayerMenu() {
		while (true) {
			System.out.println("\n=== PLAYER MENU === ");
			System.out.println("1. View Pokemon");
			System.out.println("2. Battle & Catch");
			System.out.println("3. Heal Pokemon");
			System.out.println("4. View Leaderboard");
			System.out.println("5. Logout");
			System.out.print("Choose option: ");
			
			int choice = scanner.nextInt();
			
			switch (choice) {
			    case 1:
			    	viewPokemon();
			    	break;
			    case 2:
			    	battleAndCatch();
			    	break;
			    case 3:
			    	healPokemon();
			    	break;
			    case 4:
			    	viewLeaderboard();
			    	break;
			    case 5:
			    	saveAndLogout();
			    	return;
			    default:
			    	System.out.println("Inavlid choice!!");
			}
		}
	}
	private void viewPokemon() {
		System.out.println("\n=== YOUR POKEMON ===");
		System.out.println("Poke Balls: " + currentPlayer.getPokeBalls());
		System.out.println("Wins: " + currentPlayer.getWins());
		System.out.println("Ga-Ole Medals: " + currentPlayer.getMedals());
		ArrayList<Pokemon> pokemons = currentPlayer.getPokemons();
		for (int i = 0; i < pokemons.size(); i++) {
			System.out.println((i + 1) + ". " + pokemons.get(i));
		}
	}
	private void battleAndCatch() {
		ArrayList<Pokemon> pokemons = currentPlayer.getPokemons();
		
		//check if any pokemon is up
		boolean hasAvailablePokemon = false;
		for (Pokemon p :  pokemons) {
			if (!p.isAsleep()) {
				hasAvailablePokemon = true;
				break;
			}
		}
		if (!hasAvailablePokemon) {
			System.out.println("All your pokemons are sleeping... Please wait or heal them.");
			return;
		}
		System.out.println("\nChoose stage (1-5, higher = harder):");
		int stage = scanner.nextInt();
		
		if (stage < 1 || stage > 5) {
			System.out.println("Inavlid stage!");
			return;
		}
		System.out.println("Choose your Pokemon:");
		for (int i = 0; i < pokemons.size(); i++) {
			if (!pokemons.get(i).isAsleep()) {
				System.out.println((i + 1) + ". " + pokemons.get(i));
			}
		}
		int pokemonChoice = scanner.nextInt() - 1;
		if (pokemonChoice < 0 || pokemonChoice >= pokemons.size() || pokemons.get(pokemonChoice).isAsleep()) {
			System.out.println("Insalid choice or Pokemon is sleeping!");
			return;
		}
		Pokemon playerPokemon = pokemons.get(pokemonChoice);
		Pokemon wildPokemon = PokemonFactory.createWildPokemon(stage);
		
		System.out.println("A wild " + wildPokemon.getName() + " appeared!");
		
		boolean won = BattleSystem.battle(playerPokemon, wildPokemon);
		
		if (won) {
			System.out.println("You won the battle!");
			currentPlayer.addWin();
			
			//Award medals for winning
			int medalsEarned = 10 + (int)(Math.random() * 10);
			currentPlayer.addMedals(medalsEarned);
			
			if (currentPlayer.getPokeBalls() > 0) {
				System.out.println("Do you want to catch a random pokemon? (1=Yes, 2=No)");
				int catchChoice = scanner.nextInt();
				
				if (catchChoice == 1 && currentPlayer.usePokeBall()) {
					//Fresh copy with full HP
					Pokemon caughtPokemon = PokemonFactory.createWildPokemon(stage);
					currentPlayer.addPokemon(caughtPokemon);
					System.out.println("You caught " + caughtPokemon.getName() + "!");
				}
			} else {
				System.out.println("No Poke Balls left to catch Pokemon!");
			}
		} else {
			System.out.println("You lost the battle!");
		}
		
	}
	private void healPokemon() {
		ArrayList<Pokemon> pokemons = currentPlayer.getPokemons();
		
		System.out.println("Choose Pokemon to heal: ");
		for (int i = 0; i < pokemons.size(); i++) {
			System.out.println((i + 1) + ". " + pokemons.get(i));
		}
		int choice = scanner.nextInt() - 1;
		if (choice >= 0 && choice < pokemons.size()) {
			pokemons.get(choice).heal();
			System.out.println(pokemons.get(choice).getName() + " is now healing!");
		} else {
			System.out.println("Invalid choice!");
		}
	}
	
	private void viewLeaderboard() {
		System.out.println("\n=== LEADERBOARD ===");
		players.values().stream()
		       .sorted((p1, p2) -> Integer.compare(p2.getWins(), p1.getWins()))
		       .forEach(p -> System.out.println(p.getUsername() + ": " + p.getWins() + " wins"));
	}
	private void saveAndLogout() {
		System.out.println("Saving game data...");
		FileManager.savedPlayers(players);
		System.out.println("Logged out successfully!");
		currentPlayer = null;
	}
}