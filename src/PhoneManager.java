import java.util.Scanner;

public class PhoneManager {

    ProductsData productsData =new ProductsData();
     public void phoneMenu(Scanner scanner) {
        while (true) {
            System.out.println("\nPhone Operations Menu");
            System.out.println("1. List Phones");
            System.out.println("2. Filter Phones by Brand");
            System.out.println("3. Add Phone");
            System.out.println("4. Remove Phone by ID");
            System.out.println("5. Back to Main Menu");
            System.out.print("Choose an option: ");
            int option = scanner.nextInt();

            switch (option) {
                case 1:
                    productsData.listPhones();
                    break;
                case 2:
                    productsData.listPhones();
                    System.out.print("Enter Brand Id: ");
                    int phoneBrandId = scanner.nextInt();
                    productsData.filterPhonesByBrand(phoneBrandId);
                    break;
                case 3:
                    productsData.addPhone(scanner);
                    break;
                case 4:
                    productsData.listPhones();
                    System.out.print("Enter Phone ID to remove: ");
                    int phoneId = scanner.nextInt();
                    productsData.removePhoneById(phoneId);
                    break;
                case 5:
                    return;
                default:
                    System.out.println("Invalid option, please try again.");
            }
        }
    }
}
