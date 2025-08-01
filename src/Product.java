

public class Product {
    private int id;
    private String name;
    private int ram;
  private brand brand;




  public Product(int id, String name,int ram, brand brand) {
    this.id = id;
    this.name = name;
    this.ram = ram;
    this.brand = brand;
   
}





  public String toString() {
        return String.format("| %-4d | %-20s | %-10s | %-7d |",
                             id, name,ram, brand.getName());
    }





   public int compareTo(Product o) {
        return this.id - o.id; // ID'ye göre sıralar
    }

    public int getId() {
        return id;
    }
    public void setId(int id) {
        this.id = id;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public int getRam() {
        return ram;
    }
    public void setRam(int ram) {
        this.ram = ram;
    }
 public brand getBrand() {
    return brand;
}

public void setBrand(brand brand) {
    this.brand = brand;
}

    }

    


