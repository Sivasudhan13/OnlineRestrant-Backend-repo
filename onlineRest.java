abstract class Restaurant{
    //name for restaurant
    String name ;

    //parameter to get the rest name

    Restaurant(String name){
        
        this.name=name;
    }

    //display the name 
    void DisplayRestName(){
        System.out.println("The restaruant name : "+name);
    }

    //preparing food
    abstract void foodPreparation();

}


//payment 
interface payment{
    void pay(double ammount);
}

//child class   //child          // interface

 class PizzaHut extends Restaurant implements payment{

    PizzaHut(String name){

        super(name);
    }

     
    @Override
    void foodPreparation(){
        
        System.out.println("preparring food ");
    }
    
    @Override
    public void pay(double ammount){
        System.out.println("tThe payment amount is : "+ammount);
    }

}




//entery point
public class onlineRest{

    public static void main(String[] args) {
        

        PizzaHut p1=new PizzaHut("pizzahut");
        p1.DisplayRestName();
        p1.foodPreparation();
        p1.pay(499);


    }
}