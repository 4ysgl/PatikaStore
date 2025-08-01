
import java.util.Scanner;

public class brand {


    Scanner scanner = new Scanner(System.in);

    private int id;
    private String name;

 

    public brand(int id, String name) {
        this.id = id;
        this.name = name;
    }
 public int compareTo(brand o) {
        return 0;
    }

    @Override
    public String toString() {
        return "Brand{id=" + id + ", name='" + name + "'}";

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

   

}
