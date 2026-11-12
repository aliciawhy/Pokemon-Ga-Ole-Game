class PokemonFactory {
	public static Pokemon createWildPokemon(int stage) {
		String[] fireNames = {"Charmander", "Vulpix", "Growlithe"};
		String[] waterNames = {"Squirtle", "Psyduck", "Staryu"};
		String[] grassNames = {"Bulbasaur", "Oddish", "Bellsprout"};
		
		int type = (int)(Math.random() * 3);
		int baseHp = 80 + (stage * 20);
		int baseAttack = 25 + (stage * 10);
		int level = stage * 5 + 5;
		
		switch (type) {
		    case 0:
		    	return new FirePokemon(fireNames[(int)(Math.random() * fireNames.length)], baseHp, baseAttack, level);
		    case 1:
		    	return new WaterPokemon(waterNames [(int)(Math.random() * waterNames.length)], baseHp, baseAttack, level);
		    default:
		    	return new GrassPokemon(grassNames [(int)(Math.random() * grassNames.length)], baseHp, baseAttack, level);
		}
	}
	public static Pokemon createStarterPokemon(int choice) {
		switch (choice) {
		    case 1:
		    	return new FirePokemon("Charmander", 100, 30, 5);
		    case 2:
		    	return new WaterPokemon("Squirtle", 100, 30, 5);
		    case 3:
		    	return new GrassPokemon("Bulbasaur", 100, 30, 5);
		    default:
		    	return new FirePokemon("Charmander", 100, 30, 5);
		}
	}
}