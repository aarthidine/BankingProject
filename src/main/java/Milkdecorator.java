public class Milkdecorator   extends Cofffeedecorator{
    public Milkdecorator( Coffee c) {
        super(c);
    }
    public String desc(){
        return  c .desc()+"milk ";

    }
    public int cost(){
        return c.cost()+ 10;
    }
}
