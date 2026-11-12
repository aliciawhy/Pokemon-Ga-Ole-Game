import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;

class FileManager {
	private static final String PLAYERS_FILE = "players.txt";
	private static boolean hasBeenSaved = false;	
	
	public static void savedPlayers(HashMap<String, Player> players) {
		if (hasBeenSaved) {
			return; 
		}
		try (PrintWriter writer = new PrintWriter(new FileWriter(PLAYERS_FILE))) {
			for (Player player : players.values()) {
				writer.println("PLAYER:" + player.getUsername() + "," + player.getPokeBalls() + "," + player.getWins() + "," + player.getMedals());
				
				for (Pokemon pokemon : player.getPokemons()) {
					writer.println("POKEMON:" + pokemon.getClass().getSimpleName() + "," + pokemon.getName() + "," + pokemon.getType() + "," + pokemon.getHp() + "," + pokemon.getMaxHp() + "," + pokemon.getAttack() + "," + pokemon.getLevel());
				}
				writer.println("END_PLAYER");
			}
			hasBeenSaved = true;
			System.out.println("\nGame saved successfully.");
			System.out.println("See you next time! :D");
		} catch (IOException e) {
			System.out.println("Error saving game: " + e.getMessage());
		}
	}
	
	public static HashMap<String, Player> loadPlayer() {
		HashMap<String, Player> players = new HashMap<>();
		File file = new File(PLAYERS_FILE);
		
		if (!file.exists()) {
			System.out.println("No previous data found. Starting fresh!!");
			return players;
		}
		
		try (BufferedReader reader = new BufferedReader(new FileReader(PLAYERS_FILE))) {
			String line;
			Player currentPlayer = null;
			
			while ((line = reader.readLine()) != null) {
				if (line.startsWith("PLAYER:")) {
					String[] parts = line.substring(7).split(",");
					currentPlayer = new Player(parts[0]);
					currentPlayer.setPokeBalls(Integer.parseInt(parts[1]));
					currentPlayer.setWins(Integer.parseInt(parts[2]));
					if (parts.length > 3) {
						currentPlayer.setMedals(Integer.parseInt(parts[3]));
					}
				} else if (line.startsWith("POKEMON:") && currentPlayer != null) {
					String[] parts = line.substring(8).split(",");
					String className = parts[0];
					String name = parts[1];
					String type = parts[2];
					int hp = Integer.parseInt(parts[3]);
					int maxHp = Integer.parseInt(parts[4]);
					int attack = Integer.parseInt(parts[5]);
					int level = Integer.parseInt(parts[6]);
					
					Pokemon pokemon = createdPokemonFromData(className, name, hp, maxHp, attack, level);
					if (pokemon != null) {
						currentPlayer.addPokemon(pokemon);
					}
				}else if (line.equals("END_PLAYER") && currentPlayer != null) {
					players.put(currentPlayer.getUsername(), currentPlayer);
					currentPlayer = null;
				}
			}
			System.out.println("Game laoded successfully!! Found " + players.size() + " players.");
		}catch (IOException e) {
			System.out.println("Error laoding game: " + e.getMessage());
		}catch (NumberFormatException e) {
			System.out.println("Error parsing save file: " + e.getMessage());
		}
		
		return players;
	}
	
	private static Pokemon createdPokemonFromData(String className, String name, int hp, int maxHp, int attack, int level) {
		Pokemon pokemon = null;
		
		switch (className) {
		    case "FirePokemon":
		    	pokemon = new FirePokemon(name, maxHp, attack, level);
		    	break;
		    case "WaterPokemon":
		    	pokemon = new WaterPokemon(name, maxHp, attack, level);
		    	break;
		    case "GrassPokemon":
		    	pokemon = new GrassPokemon(name, maxHp, attack, level);
		    	break;
		}
		
		if (pokemon != null) {
			pokemon.setCurrentHp(hp);
		}
		
		return pokemon;
	}
	public static void resetSaveFlag() {
		hasBeenSaved = false;
	}
	
}