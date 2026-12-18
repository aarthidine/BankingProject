public class Foreigncar {

    private String carname;
    private String carbrand;
    private int carprize;

    public Foreigncar(String carname, String carbrand, int carprize) {
        this.carname = carname;
        this.carbrand = carbrand;
        this.carprize = carprize;

    }


    public String getcarname() {
        return carname;
    }

    public String getcarbrand() {
        return carbrand;
    }

    public int getcarprize() {
        return carprize;
    }
}
