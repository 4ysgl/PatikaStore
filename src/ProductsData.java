import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class ProductsData {
    private final ArrayList<brand> brands = new ArrayList<>();
    private final ArrayList<Notebook> notebooks = new ArrayList<>();
    private final ArrayList<Phone> phones = new ArrayList<>();

    public ProductsData() {
        loadBrands();
        loadNotebooks();
        loadPhones(); // Constructor'da otomatik markaları ve notebookları yükle
    }

    // BRAND İŞLEMLERİ
    private void loadBrands() {
        brands.add(new brand(1, "Apple"));
        brands.add(new brand(2, "Asus"));
        brands.add(new brand(3, "Casper"));
        brands.add(new brand(4, "HP"));

        brands.sort(Comparator.comparing(brand::getName)); // Alfabetik sırala
    }

    public void listBrands() {
        System.out.println("\nMarkalar\n-----------------------");
        for (brand brand : brands) {
            System.out.printf("| %-2d | %-10s |\n", brand.getId(), brand.getName());
        }
    }

    public ArrayList<brand> getBrands() {
        return brands;
    }

    public brand getBrandByName(String name) {
        for (brand b : brands) {
            if (b.getName().equalsIgnoreCase(name)) {
                return b;
            }
        }
        return null;
    }

    // PHONE
    // İŞLEMLERİ---------------------------------------------------------------------------------------------------
    public void loadPhones() {
        phones.add(new Phone(1, "iPhone 13", 6, 6.1f, brands.get(0), 29999.99));
        phones.add(new Phone(2, "Samsung S21", 8, 6.2f, brands.get(1), 25999.50));
    }

    public void listPhones() {
        System.out.println("\nPhone List");
        System.out.println("--------------------------------------------------------------------------------------");
        System.out.println("| ID | Product Name        | RAM | Screen | Brand     | Price        |");
        System.out.println("--------------------------------------------------------------------------------------");

        for (Phone phone : phones) {
            System.out.printf("| %-2d | %-20s | %-3d | %-6.1f | %-10s | %10.2f TL |\n",
                    phone.getId(),
                    phone.getName(),
                    phone.getRam(),
                    phone.getScreenSize(),
                    phone.getBrand().getName(),
                    phone.getPrice());
        }

        System.out.println("--------------------------------------------------------------------------------------");
    }

    public void removePhoneById(int id) {
        phones.removeIf(phone -> phone.getId() == id);
        System.out.println("Phone removed.");
    }

    public void addPhone(Scanner scanner) {
        listBrands();

        System.out.print("Enter Phone ID: ");
        int id = scanner.nextInt();

        System.out.print("Enter Brand ID: ");
        int brandId = scanner.nextInt();
        scanner.nextLine(); // dummy for newline after nextInt

        System.out.print("Product Name: ");
        String name = scanner.nextLine();

        System.out.print("Price (TL): ");
        double price = scanner.nextDouble();

        System.out.print("Screen Size (inches): ");
        double screenSize = scanner.nextDouble();

        System.out.print("RAM (GB): ");
        int ram = scanner.nextInt();

        // Güvenlik: Brand ID kontrolü
        if (brandId < 1 || brandId > brands.size()) {
            System.out.println("Invalid brand ID! Phone not added.");
            return;
        }

        phones.add(new Phone(id, name, ram, (float) screenSize, brands.get(brandId - 1), price));
        System.out.println("✅ Phone added successfully!");
        listPhones();
    }

    public void filterPhonesByBrand(int brandId) {
        boolean found = false;
        for (Phone phone : phones) {
            if (phone.getBrand().getId() == brandId) {
                System.out.println(phone);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No products available under the selected brand.");
        }
    }

    // NOTEBOOK
    // İŞLEMLERİ---------------------------------------------------------------------------------------------------------------
    public void loadNotebooks() {
        notebooks.add(new Notebook(1, "Macbook Air", 8, 512, brands.get(0), 55));
        notebooks.add(new Notebook(3, "Asus ZenBook", 16, 1024, brands.get(1), 44));
        notebooks.add(new Notebook(8, "Casper Nirvana", 8, 256, brands.get(2), 75));
        notebooks.add(new Notebook(4, "HP Pavilion", 16, 512, brands.get(3), 14));
          notebooks.add(new Notebook(8, " deneme", 8, 256, brands.get(0), 75));
        notebooks.add(new Notebook(4, "HP deneme", 6, 52, brands.get(0), 14));
        
    }
 public void filterNotebooksByBrand(int id) {
        boolean found = false;
     notebooks.sort(Comparator.comparingInt(n -> n.getBrand().getId()));

for (Notebook n : notebooks) {
    System.out.println(n);
}
    }
    public void addNotebook(Scanner scanner) {
        listBrands();
        System.out.print("Enter Notebook ID: ");
        int id = scanner.nextInt();

        System.out.println("Enter Brand Id:");
        int brandId = scanner.nextInt();

        System.out.println("Product name:");
        scanner.nextLine();
        String name = scanner.nextLine();

        System.out.print("RAM: ");
        int ram = scanner.nextInt();

        System.out.print("Storage: ");
        int storage = scanner.nextInt();

        System.out.print("Screen Size: ");
        int screenSize = scanner.nextInt();

        notebooks.add(new Notebook(id, name, ram, storage, brands.get(brandId - 1), screenSize));
        System.out.println("Notebook added!");
    }
  public void removeNotebookById(int id) {
        notebooks.removeIf(notebook -> notebook.getId() == id);
        System.out.println("Notebook removed."); 
    }
    public void listNotebooks() {
        System.out.println("\nNotebook List");
        System.out.println("---------------------------------------------------------------");
        System.out.println("| ID | NAME           | RAM  | SCREEN     | BRAND       |");
        System.out.println("---------------------------------------------------------------");

        for (Notebook notebook : notebooks) {
            System.out.printf("| %2d | %-14s | %4d | %-10s | %-10s |\n",
                    notebook.getId(),
                    notebook.getName(),
                    notebook.getRam(),
                    notebook.getScreenSize(),
                    notebook.getBrand().getName());
        }

        System.out.println("---------------------------------------------------------------");
    }

}