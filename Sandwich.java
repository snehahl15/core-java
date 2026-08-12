class Sandwich{
	
	Sandwich(int id,String name){
		System.out.println("Sandwich constructor invoked");
	this.id = id;
		this.name = name;
		
		
		
	}
	
	
//instance variable
int id;
String name;


public void sandwichDetails(){
	System.out.println("sandwichDetails Are:");
	System.out.println("The id is:"+id);
	System.out.println("The name is:"+name);
	System.out.println("------------");
	
}


}