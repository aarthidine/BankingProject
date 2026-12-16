 public class Main{
     public static  void main(String[] args){
        Foodfactory f = new Foodfactory();
        Food f1= f.getFood("pizza");
        f1.eat();
        Food f2 =  f.getFood("burger");
        f2.eat();
         Food f3 =  f.getFood("pasta");
         f3.eat();
         Food f4 =  f.getFood("the food not serve");
         f4.eat();






     }
 }



