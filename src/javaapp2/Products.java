  /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javaapp2;

/**
 *
 * @author ZWONAKA
 */

import java.util.Scanner;

public class Products {
    
    
    static Scanner input = new Scanner(System.in);
    static ReportData[] products = new ReportData[10]; //Maximum number of products
        
    public static int DisplayMenu(){
        System.out.println("Please select one of the following options:");
        System.out.println("(1) Capture a new product.");
        System.out.println("(2) Search for a product.");
        System.out.println("(3) Update a product.");
        System.out.println("(4) Delete a product.");
        System.out.println("(5) Print report.");
        System.out.println("(6) Exit Application.");
        int choice ;
        System.out.print("choice >> ");
        while(true){
            choice = input.nextInt();
            input.nextLine();
            if(!(choice > 0 && choice < 7)){
                System.out.print(" Invalid choice. Please select a number from 1 to 6. "); 
                continue;
            }
            System.out.println("");
            return choice;
        }
    }
    
    public static void CaptureProduct(){
        
        //Prevent new products from being added when the inventory is full. 
        if(ReportData.index >= products.length){
            System.out.println("Max number of products has been reached");
            return;
        }
        else{
            System.out.println("CAPTURE A NEW PRODUCT");
            System.out.println("**************************");
            
            System.out.print("Enter the product code:");
            String prodCode = input.nextLine();
            
             // Check whether the product code is already in use.
            for(int i=0;i<ReportData.index;i++){
                if(products[i]!=null && products[i].getProductCode().equalsIgnoreCase(prodCode)){
                    System.out.println("Product "+products[i].getProductName()+" is already in the system");
                   
                    return;
                }
            }
            
            System.out.print("Enter the product name:");
            String prodName = input.nextLine();
            
            System.out.println();
            System.out.println("Select the product category:");
            System.out.println("Desktop Computer - 1");
            System.out.println("Laptop - 2");
            System.out.println("Tablet - 3");
            System.out.println("Printer - 4");
            System.out.println("Gaming Console - 5");
            System.out.print("Product category >> ");
           
            
            int category;
            
            while(true){
                category = input.nextInt();
                input.nextLine();
                if(category < 1 || category > 5){
                    System.out.println(" That is not a valid category — pick 1 to 5");
                    continue;
                }
                break;
            }
            System.out.println("");
            System.out.print("Warranty period - enter 1 for 6 months, or press any other key for 2 years: ");
            String warranty = input.nextLine();
            double warrantyMonths;
            if("1".equals(warranty.trim())){
                warrantyMonths = 6.0;
            }
            else{
                warrantyMonths = 24.0;
            }
            System.out.println("");
            System.out.print("Enter the price for " + prodName + " >> ");
            double price;
            while(true){
                price = input.nextDouble();
                input.nextLine();
                if(price < 0){
                    System.out.println("Price cannot be negative,Enter price again:");
                    continue;
                }
                break;
            }
            
            int stock;
            while(true){
                System.out.print("Enter Stock level for " + prodName + " >> ");
                stock = input.nextInt();
                input.nextLine();
                if(stock < 0){
                    System.out.println("Stock cannot be negative");
                    continue;
                }
                break;
            }
            
            System.out.print("Who is the supplier for  " + prodName + "  >> ");
            String supplier = input.nextLine();
            
            ReportData newProduct = new ReportData(prodCode.trim(), prodName.trim(), warrantyMonths, category, price, stock, supplier);
            SaveProduct(newProduct);
        }
    }
   
    public static void SaveProduct(ReportData newProduct){
        // Place the new product in the next available array position
        products[ReportData.index] = newProduct;  
        ReportData.index++; // Counter ticks up exactly once per save
        
        System.out.println("Saved! " + newProduct.getProductName() + " has been added to the BRIGHT FUTURE TECHNOLOGIES APPLICATION System");
    }

    public static void SearchProduct(){
        System.out.print("Please enter the product code to search: ");
        String prodCode = input.nextLine();
        
        for(int i = 0; i < ReportData.index; i++){
            if(products[i] != null && products[i].getProductCode().equals(prodCode)){
                System.out.println("*************************************************");
                System.out.println("PRODUCT SEARCH RESULTS");
                System.out.println("*************************************************");
                System.out.println("PRODUCT CODE: " + products[i].getProductCode());
                System.out.println("PRODUCT NAME: " + products[i].getProductName());
                System.out.println("PRODUCT WARRANTY: " + (products[i].getWarranty() / 12) + " years");
                System.out.println("PRODUCT CATEGORY: " + CategName(products[i].getCategory()));
                System.out.println("PRODUCT PRICE: R" + products[i].getPrice());
                System.out.println("PRODUCT STOCK LEVELS: " + products[i].getstockLevels());
                System.out.println("PRODUCT SUPPLIER: " + products[i].getSupplier());
                return;
            }   
        }
        System.out.println("The product could not be found");
        return;
    }
    
    public static void DeleteProduct(){
        System.out.print("Please enter the product code to delete: ");
        String prodCode = input.nextLine();
        
        boolean found = false;
        
         // Search only through the products currently stored in the inventory.
        for(int i = 0; i < ReportData.index; i++){


            if(products[i] != null && products[i].getProductCode().equals(prodCode)){//check if the index we on is not null helps avoid outOfBounds error
                found = true;
                System.out.println("Are you sure that you want to delete? (y) for yes, any other key to cancel");
                String confirm = input.nextLine();
                if("y".equalsIgnoreCase(confirm.trim())){
                    
                    //loop for shifting things left 
                    for (int j = i; j < ReportData.index - 1; j++) {//we minusing coz sure, < will stop at the last index but we wanna delete and leave last index empty,hence this
                        products[j] = products[j + 1];//replaces item on the current index with item from next index
                    }
                    //deleting the last index duplicate so it can be reused for another product
                    products[ReportData.index - 1] = null;
                    
                    ReportData.index--; // Static variable for tracking number of objects in ReportData class is reduced by 1
                    System.out.println("Product deleted successfully.");
                    break;
                }
                else{
                    System.out.println("Cancellation successful");
                }
            } 
        } 
        if(!found){//will only be true  if variable found is still false meaning when product was not found
            System.out.println("The product was not found in the system");
        }
        
    }
    public static void UpdateProduct(){
    System.out.print("Please enter the product code to update: ");
    String prodCod = input.nextLine().trim();
    boolean code = false;
    
    for(int i = 0; i < ReportData.index; i++){
        if(products[i] != null && products[i].getProductCode().equals(prodCod)){
            code = true;
            
            // updating the product name section
            System.out.print("Update the warranty? (y) Yes, (n) No ");
            while(true){
                String warrInput = input.nextLine().trim().toLowerCase();
                if(warrInput.isEmpty()){
                    System.out.print("Please enter 'y' or 'n': ");
                    continue;
                }
                char warr = warrInput.charAt(0);
                
                if(warr == 'y'){
                    System.out.print("Indicate the new product warranty. Enter (1) for 6 months or any other key for 2 years. ");
                    String warranty = input.nextLine();
                    if("1".equals(warranty.trim())){
                        products[i].setWarranty(6);
                    }
                    else{
                        products[i].setWarranty(24);
                    }
                    break;
                }
                else if(warr == 'n'){
                    System.out.println("Warranty information left unchanged");
                    break;
                }
                else{
                    System.out.print("Invalid choice. Please enter y or n: ");;
                }
            }
            
            // Ask whether the product price should be updated.
            System.out.print("Update the price? (y) Yes, (n) No ");
            while(true){
                String costInput = input.nextLine().trim().toLowerCase();
                if(costInput.isEmpty()){
                    System.out.print("Please enter 'y' or 'n': ");
                    continue;
                }
                char cost = costInput.charAt(0);
                
                if(cost == 'y'){
                    while(true){
                        System.out.print("Enter the new price for >> " + products[i].getProductName() + " ");
                        double p = input.nextDouble();
                        input.nextLine();
                        products[i].setPrice(p);
                        break;
                    } 
                    break;
                }
                else if(cost == 'n'){
                    System.out.println("Price left unchanged");
                    break;
                }
                else{
                    System.out.print("Invalid choice. Please enter 'y' or 'n': ");
                }
            }
            
            //Ask whether the current stock level should be changed
            System.out.print("Update the stock level? (y) Yes, (n) No ");
            while(true){
                String choiceInput = input.nextLine().trim().toLowerCase();
                
                if (choiceInput.isEmpty()) {
                    System.out.print("Please enter 'y' or 'n': ");
                    continue;
                }
                choiceInput = choiceInput.toLowerCase();//making sure
                char stok = choiceInput.charAt(0);
                
                if(stok == 'y'){
                    while(true){
                        System.out.print("Enter the new stock level for " + products[i].getProductName() + " >> ");
                        int newStock = input.nextInt();
                        input.nextLine();
                        
                        if(newStock >= 0){
                            products[i].setStockLevels(newStock);//changing stock level
                            break; 
                        }
                        else{
                            System.out.println("Stock cannot be negative.");
                        }
                    }
                    break; 
                }
                else if(stok == 'n'){
                    System.out.println("Stock level left unchanged.");
                    break; 
                }
                else{
                    System.out.print("Invalid character entered! Enter (y) for Yes or (n) for No: ");
                } 
            }
            
            // Successful completion path inside the match block
            System.out.println("Product details updated successfully.");
            
            return; 
        }
    } 
    
    
    if(!code){//message to be displayed if the loop doesn't find any products in the system
        System.out.println("Product not found");//message to the user
        
    }
}
    public static void PrintProductReport(){
        System.out.println("PRODUCT REPORT");
        System.out.println("=====================================================================================");
        
        if(ReportData.index == 0){//this if statement is to ensure that the array isn't empty,if condition true then we return nothing
            System.out.println("No products available.");
            System.out.println("");
            
            return;
        }
        double total = 0;
        for(int i = 0; i < ReportData.index; i++){
            
            
         // Add the value of every unit currently in stock.
            total += products[i].getPrice() * products[i].getstockLevels();
            
            
            System.out.println("PRODUCT " + (i + 1));
            System.out.println("-------------------------------------------------------------------------------------");
            System.out.println("PRODUCT CODE >> " + products[i].getProductCode());
            System.out.println("PRODUCT NAME >> " + products[i].getProductName());
            double warranty = products[i].getWarranty() / 12;
            System.out.println("PRODUCT WARRANTY >> " + warranty+ " years");
            System.out.println("PRODUCT CATEGORY >> " + CategName(products[i].getCategory()));
            System.out.println("PRODUCT PRICE >> " + products[i].getPrice());
            System.out.println("PRODUCT STOCK LEVELS >> " + products[i].getstockLevels());
            System.out.println("PRODUCT SUPPLIER >> " + products[i].getSupplier());
            System.out.println("-------------------------------------------------------------------------------------");  
        }
        System.out.println("==================================================================================");
        System.out.println("TOTAL PRODUCT COUNT: " + ReportData.index);
        System.out.println("TOTAL PRODUCT VALUE: R " + total);
        double average = total / ReportData.index;
        System.out.println("AVERAGE PRODUCT VALUE: R " + average);
        System.out.println("==================================================================================");
        
    }
    public static String CategName(int category){
        switch (category) {
            case 1:
                return "Desktop Computer";
            case 2:
                return "Laptop";
            case 3:
                return "Tablet";
            case 4:
                return "Printer";
            case 5:
                return "Gaming Console";
            default:
                break;
        }
        return "Unknown Category";
    }
    public static void ExitApplication(){
        System.exit(0);
    }
}
    


    

