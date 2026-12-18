public class Foriegnadapter implements Car  {
    Foreigncar f;
    public Foriegnadapter( Foreigncar f){
        this.f = f;

    }
    @Override
    public String getname(){
        return f.getcarname();
    }

    @Override
    public String getbrand(){
        return f.getcarbrand();
    }
    @Override
    public int  getprize(){
        return f.getcarprize();
    }



}