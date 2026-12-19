
 public class Main{
     public static  void main(String[] args){
        Coffee c = new Sugardecorator(new Milkdecorator( new Basiccoffee()));
         System.out.println(c.desc());
         System.out.println(c.cost());
     }
 }



