 import java .util.List ;
 public class Main{
     public static  void main(String[] args){
         Cardealer client = new Cardealer();
         List<Car> cars = client.getCarList();

         for (Car car : cars) {
             System.out.println(car.getname() + "->" + car.getbrand() + "->" + car.getprize() + " ->");
         }



     }
 }



