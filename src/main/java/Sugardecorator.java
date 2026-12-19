public class Sugardecorator extends Cofffeedecorator {
    public Sugardecorator( Coffee c) {
        super(c);
    }
    public String desc(){
        return  c .desc()+"sugar  ";

    }
    public int cost(){
        return c.cost()+ 10  ;
    }
}
