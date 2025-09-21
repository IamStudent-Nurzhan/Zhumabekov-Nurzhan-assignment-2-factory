public class Main {
    public static void main(String[] args) {
        BirdFactory factory = new BirdFactory();

        IBird Eagle = factory.createBird("EAGLE");
        Eagle.fly(); // The eagle flies high!

        IBird Chicken = factory.createBird("CHICKEN");
        Chicken.fly(); // The chicken can barely fly...
    }
}