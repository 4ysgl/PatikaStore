import java.util.Scanner;

public class NotebookManager {
    private ProductsData productsData = new ProductsData();
    private PatikaStore patikaStore;

    public NotebookManager(PatikaStore patikaStore) {
        this.patikaStore = patikaStore;
    }

    public void notebookMenu(Scanner scanner) {
        while (true) {
            System.out.println("\nNotebook Operations Menu");
            System.out.println("1. List Notebooks");
            System.out.println("2. Filter Notebooks by Brand");
            System.out.println("3. Add Notebook");
            System.out.println("4. Remove Notebook by ID");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose an option: ");
            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    productsData.listNotebooks();
                    break;
                case 2:
                    productsData.listNotebooks();
                    System.out.print("Enter Brand Id: ");
                    int notebookBrandId = scanner.nextInt();
                    productsData.filterNotebooksByBrand(notebookBrandId);
                    break;
                case 3:
                    productsData.addNotebook(scanner);
                    productsData.listNotebooks();
                    break;
                case 4:
                    productsData.listNotebooks();
                    System.out.print("Enter Notebook ID to remove: ");
                    int notebookId = scanner.nextInt();
                    productsData.removeNotebookById(notebookId);
                    productsData.listNotebooks();
                    break;
                case 5:
                    return; // işte bu seni Start() metoduna geri döndürür
                default:
                    System.out.println("Invalid option, please try again.");
            }
        }
    }
}
