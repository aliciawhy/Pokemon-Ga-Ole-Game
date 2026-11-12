class BattleSystem {
	public static boolean battle(Pokemon playerPokemon, Pokemon wildPokemon) {
		System.out.println("\n=== BATTLE START!! ===");
		System.out.println(playerPokemon.getName() + " vs " + wildPokemon.getName());
		
		while (playerPokemon.isAlive() && wildPokemon.isAlive()) {
			//player's turn
			playerPokemon.attack(wildPokemon);
			if (!wildPokemon.isAlive()) {
				System.out.println(wildPokemon.getName() + " defeated :D ");
				return true;
			}
			
			//wild pokemon's turn
			wildPokemon.attack(playerPokemon);
			if (!playerPokemon.isAlive()) {
				System.out.println(playerPokemon.getName() + " defeated :( ");
				return false;
			}
			
			System.out.println(playerPokemon.getName() + " HP: " + playerPokemon.getHp());
			System.out.println(wildPokemon.getName() + " HP: " + wildPokemon.getHp());
			
			//delay for readability during battle
			try {
				Thread.sleep(1000);
			} catch (InterruptedException e) {
				Thread.currentThread().interrupt();
			}
		}
		
		return false;
	}
}