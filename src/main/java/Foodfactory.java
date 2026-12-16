public class Foodfactory {
    public Food getFood(String a){

        if (a.equalsIgnoreCase("pizza")) {
            return new pizza();
        }
        else if (a.equalsIgnoreCase("burger")) {
            return new burger();
        }
        else if (a.equalsIgnoreCase("pasta")) {
            return new pasta();
        }
        else {
            throw new IllegalArgumentException("the food not serve");
        }
    }
}
