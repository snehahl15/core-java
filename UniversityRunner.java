class UniversityRunner { 

    public static void main(String[] args) {
          String collegeName="KVG College of Engineering";
        String[] courses = University.getCourseByCollegeName(collegeName);
		System.out.println("the courses are:");
        
            for (  String colleageCorses :courses ) {
                System.out.println(colleageCorses);
            }
       
	}
}	
        