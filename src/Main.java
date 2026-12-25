import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);   // reading input: provided for you
        Product[] products = new Product[10];  // an array with room for 10 products
        int count = 0;                         // how many products are stored so far
        int choice;
        do {
            System.out.println("\n--- Campus Cafe Inventory ---");
            System.out.println("1. Add product");
            System.out.println("2. Display all products");
            System.out.println("3. Total stock value");
            System.out.println("4. Average price");
            System.out.println("5. Restock a product");
            System.out.println("6. Duplicate a product");
            System.out.println("0. Exit");
            System.out.print("Choose: ");
            choice = sc.nextInt();
            sc.nextLine();   // clears the leftover newline after nextInt()
            if (choice < 0 || choice > 6) {
                System.out.println("Invalid choice, try again.");
            }
            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Price: ");
                    double price = sc.nextDouble();
                    System.out.print("Quantity: ");
                    int quantity = sc.nextInt();
                    sc.nextLine();
                    if(count<=10){
                        if(price > 0 && quantity >= 0){
                            Product p1 = new Product(name, price, quantity);
                            products[count] = p1;
                            count++;
                        }else{
                            System.out.println("Invalid Price or Quantity");
                        }
                    }else{
                        System.out.println("Products array is full");
                    }
                    break;
                case 2:
                    if(count==0){
                        System.out.println("No products available.");
                    }else{
                        for(int i = 0 ; i < count; i++){
                            System.out.println("Product " + (i + 1));
                            products[i].display();
                        }
                    }
                    break;
                case 3:
                    if(count==0){
                        System.out.println("No products available.");
                    }else{
                        double total = 0;
                        for(int i =0 ; i < count; i++){
                            total += products[i].stockValue();
                        }
                        System.out.println("Total stock value: "+total);
                    }
                    break;
                case 4:
                    if(count==0){
                        System.out.println("No products available.");
                    }else{
                        double totalPrice = 0;
                        for(int i =0 ; i < count; i++){
                            totalPrice += products[i].price;
                        }
                        double averagePrice = totalPrice/count;
                        System.out.println("Average price: "+averagePrice);
                        int roundedPrice = (int) averagePrice;
                        System.out.println("Rounded down: "+roundedPrice);
                    }
                    break;
                case 5:
                    System.out.print("Product number: ");
                    int num = sc.nextInt();
                    System.out.print("Quantity to add: ");
                    int extra = sc.nextInt();
                    sc.nextLine();
                    if(num >=1 && num <= count && extra > 0){
                        products[num-1].quantity += extra;
                        products[num-1].display();
                        System.out.println("Product restocked successfully.");
                    }else{
                        System.out.println("Invalid products number or extra.");
                    }
                    break;
                case 6:
                    System.out.print("Product number: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    if(n <= count && n >0  && count <= products.length){
                        Product p1 = new Product(products[n-1]);
                        products[count] = p1;
                        count++;
                    }
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
            }
        } while (choice != 0);
        System.out.println("Products created in total: " + Product.totalProducts);
    }
}