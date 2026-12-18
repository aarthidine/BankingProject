public  class Indiancar implements  Car {
    private String name ;
    private String brand  ;
    private int prize ;
    public Indiancar(String name,String brand ,int prize ){
        this.name = name;
        this. brand = brand ;
        this .prize = prize;

    }
    @Override
    public  String getname(){
        return  name ;
    }
    @Override
    public String getbrand(){
        return brand ;
    }
    @Override
    public int getprize(){
        return prize;
    }

}
