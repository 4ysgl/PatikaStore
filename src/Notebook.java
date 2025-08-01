

public class Notebook extends Product {
    private int storage;
    private int screenSize;

    public Notebook(int id, String name, int ram, int storage, brand brand, int screenSize) {
        super(id, name, ram, brand);
        this.storage = storage;
        this.screenSize = screenSize;
    }

    public int getStorage() {
        return storage;
    }

    public int getScreenSize() {
        return screenSize;
    }

    @Override
    public String toString() {
        return String.format("| %-4d | %-20s | %-7d GB | %-7s | %-10s |",
                             getId(), getName(), getRam(), screenSize, getBrand().getName());
    }
}
