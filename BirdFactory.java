public class BirdFactory {
    public IBird createBird(String type) {
        if (type.equalsIgnoreCase("EAGLE")) {
            return new Eagle();
        }
        if (type.equalsIgnoreCase("CHICKEN")) {
            return new Chicken();
        }
        return null;
    }
}
