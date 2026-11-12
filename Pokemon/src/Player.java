import java.util.ArrayList;

class Player {
	private String username;
	private ArrayList<Pokemon> pokemons;
	private int pokeBalls;
	private int wins;
	private int medals;
	
	public Player(String username) {
		this.username = username;
		this.pokemons = new ArrayList<>();
		this.pokeBalls = 5; 
		this.wins = 0;
		this.medals = 0;
	}
	public void addPokemon(Pokemon pokemon) {
		pokemons.add(pokemon);
	}
	public void addWin() {
		wins++;
		pokeBalls += 2;
	}
	public void setPokeBalls(int pokeBalls) {
		this.pokeBalls = pokeBalls;
	}
	public void setWins(int wins) {
		this.wins = wins;
	}
	public boolean usePokeBall() {
		if (pokeBalls > 0) {
			pokeBalls--;
			return true;
		}
		return false;
	}
	public void addMedals(int amount) {
		medals += amount;
		System.out.println("You gained " + amount + " Ga-Ole medals! Total: " + medals);
		if (medals >= 100) {
			triggerReward();
			medals -= 100;
		}
	}
	public void setMedals(int medals) {
		this.medals = medals;
	}
	private void triggerReward() {
		System.out.println("Rewards Unlocked :D !!");
		System.out.println("You received 5 bonus Poke Balls! Geared up Master!");
		pokeBalls += 5;
	}
	
	//getters
	public String getUsername() {return username;}
	public ArrayList<Pokemon> getPokemons() {return pokemons;}
	public int getPokeBalls() {return pokeBalls;}
	public int getWins() {return wins;}
	public int getMedals() {return medals;}
}