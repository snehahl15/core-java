class Netflix{
	public static String[] stream(String category){
		
		if(category == "horror"){
			String horrorMovies[]={"The Conjuring","Insidious","Annabelle","IT","The Nun",
            "A Quiet Place","Bird Box","The Exorcist","Sinister","Smile",
            "Hereditary","Midsommar","The Ring","Scream","Saw",
            "Paranormal Activity","The Grudge","Evil Dead","Lights Out",
            "Oculus","It Chapter Two","The Invisible Man","Us","Get Out","The Visit"};
			return horrorMovies;
			
		}else if(category == "documentary"){
			String documentaries[]={"Our Planet","The Social Dilemma","Inside Bill's Brain",
            "Formula 1 Drive to Survive","The Last Dance",
            "Free Solo","Night on Earth","Wild India",
            "The Tinder Swindler","Making a Murderer",
            "The Game Changers","Explained","Abstract",
            "Chef's Table","The Great Hack",
            "Icarus","My Octopus Teacher","Blackfish",
            "The Rescue","Planet Earth","Cosmos",
            "Apollo 11","The Deepest Breath","Senna","Beckham"};
			return documentaries;
			
		}else if(category == "anime"){
			String[] anime={"Naruto","One Piece","Dragon Ball","Attack on Titan","Demon Slayer",
            "Jujutsu Kaisen","Death Note","Bleach","Pokemon","Hunter x Hunter",
            "My Hero Academia","Tokyo Ghoul","One Punch Man","Fullmetal Alchemist",
            "Chainsaw Man","Vinland Saga","Spy x Family","Haikyuu",
            "Black Clover","Mob Psycho","Fairy Tail","Sailor Moon",
		"Code Geass","Dr Stone","Blue Lock"};
			
			return anime;
			
		}else if(category == "action Movies"){
			String[] actions={ "John Wick","Extraction","The Gray Man","Avengers Endgame","Mad Max",
            "Gladiator","Top Gun Maverick","Mission Impossible","The Equalizer",
            "Die Hard","Terminator","Predator","Nobody","Taken",
            "The Raid","300","Black Hawk Down","Skyfall","Casino Royale",
            "Fast Five","Fury Road","Tenet","Inception","Batman Begins","Rambo"};
			return actions;
			
		}else if(category == "comedy Movies"){
			String[]comedyMovies={"The Hangover","Home Alone","Jumanji","Deadpool","Free Guy",
            "Rush Hour","Mr Bean","Yes Man","The Mask","Dumb and Dumber",
            "Central Intelligence","We are the Millers","Superbad","Grown Ups",
            "The Intern","Zoolander","21 Jump Street","22 Jump Street",
            "Borat","Click","Elf","Paul","Ted","Pitch Perfect","Night School"};
			return comedyMovies;
			
		}else if(category == "drama"){
		String[] dramas = {"Stranger Things","Wednesday", "Squid Game", "Money Heist", "All of Us Are Dead", "The Witcher", 
		"Bridgerton","Dark",  "Lucifer", "The Night Agent"};
		
			return dramas;
			
			}else if(category=="reality Show"){
				String[] realityShows = {"Too Hot to Handle", "Love Is Blind", "The Circle", "Perfect Match", "Physical: 100","Single's Inferno",
				"Selling Sunset","Queer Eye", "Nailed It!", "Rhythm + Flow"};
				 return realityShows;
				}
				else 
					return null;
				

		}



}