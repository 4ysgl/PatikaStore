import java.util.Scanner;

public class PatikaStore {
    ProductsData productsData = new ProductsData();
    NotebookManager notebookManager = new NotebookManager(this); // parametreli constructor gerekli
    PhoneManager phoneManager = new PhoneManager();

    public void Start() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n=== PatikaStore Ürün Yönetim Paneli ===");
            System.out.println("1- Marka Sırala");
            System.out.println("2- Phone İşlemleri");
            System.out.println("3- Notebook İşlemleri");
            System.out.println("0- Çıkış");
            System.out.print("Seçenek: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    productsData.listBrands();
                    break;
                case 2:
                    phoneManager.phoneMenu(scanner);
                    break;
                case 3:
                    notebookManager.notebookMenu(scanner);
                    break;
                case 0:
                    System.out.println("Çıkış yapılıyor...");
                    return;
                default:
                    System.out.println("Geçersiz seçim, tekrar deneyin.");
            }
        }
    }
}
