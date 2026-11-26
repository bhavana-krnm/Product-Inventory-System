import java.util.*;

public class ProductInventorySystem{
    static HashSet<String> categories=new HashSet<>();
    static TreeSet<String> sortedCategories=new TreeSet<>();
    static LinkedHashSet<String> recentProducts=new LinkedHashSet<>();
    static HashMap<Integer,Integer> inventory=new HashMap<>();
    static HashMap<Integer,String> productNames=new HashMap<>();
    static HashMap<Integer,String> productCategories=new HashMap<>();
    static HashMap<Integer,Double> productPrices=new HashMap<>();
    static Scanner sc=new Scanner(System.in);
    static void addProduct(){
        System.out.print("Product ID: ");
        int id=sc.nextInt();
        sc.nextLine();
        if(inventory.containsKey(id)){
            System.out.println("Product ID already exists!");
            return;
        }
        System.out.print("Product Name: ");
        String name=sc.nextLine();
        System.out.print("Category: ");
        String category=sc.nextLine();
        System.out.print("Price: ");
        double price=sc.nextDouble();
        System.out.print("Quantity: ");
        int quantity=sc.nextInt();
        if(price<0||quantity<0){
            System.out.println("Invalid Price or Quantity!");
            return;
        }
        inventory.put(id,quantity);
        productNames.put(id,name);
        productCategories.put(id,category);
        productPrices.put(id,price);
        categories.add(category);
        recentProducts.add(name);
        System.out.println("Product Added Successfully!");
    }
    static void displayProducts(){
        if(inventory.isEmpty()){
            System.out.println("No Products Found!");
            return;
        }
        System.out.println("---------- PRODUCT INVENTORY ----------");
        System.out.println("ID\tProduct\tCategory\tPrice\tQuantity");
        for(int id:inventory.keySet()){
            System.out.println(id+"\t"+productNames.get(id)+"\t"+productCategories.get(id)+"\t"+productPrices.get(id)+"\t"+inventory.get(id));
        }
        System.out.println("Total Products: "+inventory.size());
    }
    static void searchProduct(){
        System.out.print("Enter Product ID: ");
        int id=sc.nextInt();
        if(inventory.containsKey(id)){
            System.out.println("Product ID: "+id);
            System.out.println("Product Name: "+productNames.get(id));
            System.out.println("Category: "+productCategories.get(id));
            System.out.println("Price: "+productPrices.get(id));
            System.out.println("Quantity: "+inventory.get(id));
        }
        else{
            System.out.println("Product Not Found!");
        }
    }
    static void updateQuantity(){
        System.out.print("Enter Product ID: ");
        int id=sc.nextInt();
        if(!inventory.containsKey(id)){
            System.out.println("Product Not Found!");
            return;
        }
        System.out.print("Enter Quantity to Add: ");
        int quantity=sc.nextInt();
        if(quantity<0){
            System.out.println("Invalid Quantity!");
            return;
        }
        inventory.put(id,inventory.get(id)+quantity);
        System.out.println("Stock Updated Successfully!");
        System.out.println("Available Quantity: "+inventory.get(id));
    }
    static void sellProduct(){
        System.out.print("Enter Product ID: ");
        int id=sc.nextInt();
        if(!inventory.containsKey(id)){
            System.out.println("Product Not Found!");
            return;
        }
        System.out.print("Enter Quantity Sold: ");
        int quantity=sc.nextInt();
        if(quantity<=0||quantity>inventory.get(id)){
            System.out.println("Insufficient Stock!");
            return;
        }
        inventory.put(id,inventory.get(id)-quantity);
        System.out.println("Sale Completed Successfully!");
        System.out.println("Product ID: "+id);
        System.out.println("Remaining Quantity: "+inventory.get(id));
    }
    static void removeProduct(){
        System.out.print("Enter Product ID: ");
        int id=sc.nextInt();
        if(!inventory.containsKey(id)){
            System.out.println("Product Not Found!");
            return;
        }
        String name=productNames.remove(id);
        String category=productCategories.remove(id);
        inventory.remove(id);
        productPrices.remove(id);
        recentProducts.remove(name);
        if(!productCategories.containsValue(category)){
            categories.remove(category);
        }
        System.out.println("Product Removed Successfully!");
    }
    static void addCategory(){
        sc.nextLine();
        System.out.print("Enter Product Category: ");
        String category=sc.nextLine();
        if(categories.add(category)){
            System.out.println("Category Added Successfully!");
        }
        else{
            System.out.println("Category Already Exists!");
        }
    }
    static void displayCategories(){
        if(categories.isEmpty()){
            System.out.println("No Categories Found!");
            return;
        }
        System.out.println("--------- PRODUCT CATEGORIES ---------");
        for(String category:categories){
            System.out.println(category);
        }
        System.out.println("Total Unique Categories: "+categories.size());
    }
    static void displaySortedCategories(){
        sortedCategories.clear();
        sortedCategories.addAll(categories);
        if(sortedCategories.isEmpty()){
            System.out.println("No Categories Found!");
            return;
        }
        System.out.println("--------- SORTED CATEGORIES ----------");
        for(String category:sortedCategories){
            System.out.println(category);
        }
        System.out.println("First Category: "+sortedCategories.first());
        System.out.println("Last Category: "+sortedCategories.last());
        System.out.println("Descending Order: "+sortedCategories.descendingSet());
    }
    static void displayRecentProducts(){
        if(recentProducts.isEmpty()){
            System.out.println("No Products Found!");
            return;
        }
        System.out.println("--------- RECENTLY ADDED PRODUCTS ---------");
        for(String name:recentProducts){
            System.out.println(name);
        }
    }
    static void inventoryReport(){
        if(inventory.isEmpty()){
            System.out.println("No Products Found!");
            return;
        }
        int totalQuantity=0;
        int highestQuantity=-1;
        int highestId=-1;
        System.out.println("--------- INVENTORY REPORT ---------");
        for(int id:inventory.keySet()){
            int quantity=inventory.get(id);
            totalQuantity+=quantity;
            if(quantity<5){
                System.out.println("Low Stock: "+productNames.get(id)+" - "+quantity);
            }
            if(quantity>highestQuantity){
                highestQuantity=quantity;
                highestId=id;
            }
        }
        System.out.println("Total Product Units: "+totalQuantity);
        System.out.println("Product with Highest Quantity: "+productNames.get(highestId));
        System.out.println("Highest Available Quantity: "+highestQuantity);
        System.out.println("Unique Categories: "+categories);
        System.out.println("Total Unique Categories: "+categories.size());
    }

    public static void main(String[] args){
        int choice;
            System.out.println("========================================");
            System.out.println("       PRODUCT INVENTORY SYSTEM");
            System.out.println("========================================");
            System.out.println("1. Add Product");
            System.out.println("2. Display All Products");
            System.out.println("3. Search Product");
            System.out.println("4. Update Product Quantity");
            System.out.println("5. Sell Product");
            System.out.println("6. Remove Product");
            System.out.println("7. Add Product Category");
            System.out.println("8. Display Unique Categories");
            System.out.println("9. Display Sorted Categories");
            System.out.println("10. Display Recently Added Products");
            System.out.println("11. Generate Inventory Report");
            System.out.println("12. Exit");
            System.out.print("Enter Your Choice: ");
            choice=sc.nextInt();
            switch(choice){
                case 1:
                    addProduct();
                    break;
                case 2:
                    displayProducts();
                    break;
                case 3:
                    searchProduct();
                    break;
                case 4:
                    updateQuantity();
                    break;
                case 5:
                    sellProduct();
                    break;
                case 6:
                    removeProduct();
                    break;
                case 7:
                    addCategory();
                    break;
                case 8:
                    displayCategories();
                    break;
                case 9:
                    displaySortedCategories();
                    break;
                case 10:
                    displayRecentProducts();
                    break;
                case 11:
                    inventoryReport();
                    break;
                case 12:
                    break;
                default:
                    System.out.println("Invalid Choice!");
            }
        sc.close();
    }
}
