class NetflixRunner{
	public static void main (String[] args){
		String[] series = Netflix.stream("anime") ;
		System.out.println("The  lists are");
		for(String movies:series){
			System.out.println(movies);
		
		}
		
	}

}