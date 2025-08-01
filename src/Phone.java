public class Phone extends Product {
    private float screenSize;
    private double price;

    public Phone(int id, String name, int ram, float screenSize, brand brand, double price) {
        super(id, name, ram, brand);
        this.screenSize = screenSize;
        this.price = price;
    }

    public float getScreenSize() {
        return screenSize;
    }

    public double getPrice() {
        return price;
    }
}