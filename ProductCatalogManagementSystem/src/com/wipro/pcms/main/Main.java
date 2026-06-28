package com.wipro.pcms.main;

import java.util.ArrayList;

import com.wipro.pcms.entity.Product;
import com.wipro.pcms.service.CatalogService;
import com.wipro.pcms.util.CatalogOperationException;
import com.wipro.pcms.util.ProductExistsException;
import com.wipro.pcms.util.ProductNotFoundException;
public class Main {
    public static void main(String[] args) {
        ArrayList<Product> products = new ArrayList<>();
        products.add(new Product("P001", "Milk Packet", 40.0, 100));
        products.add(new Product("P002", "Shampoo", 120.0, 50));
        CatalogService service = new CatalogService(products);
        try {
            System.out.println("\n--- Adding Product ---");
            service.addProduct(new Product("P003", "Notebook", 35.0, 200));
            System.out.println("\n--- All Products ---");
            service.displayAllProducts();
            System.out.println("\n--- Updating Product ---");
            service.updateProduct("P002", "Herbal Shampoo", 150.0, 60);
            System.out.println("\n--- Searching Product ---");
            Product found = service.searchProduct("P001");
            System.out.println("Found Product : " + found.getProductName());
            System.out.println("\n--- Deleting Product ---");
            service.deleteProduct("P003");
            System.out.println("\n--- Final Product List ---");
            service.displayAllProducts();
        }
        catch (ProductExistsException |
               ProductNotFoundException |
               CatalogOperationException e) {
            System.out.println(e.getMessage());
        }
        catch (Exception e) {
            System.out.println("Unexpected Error : " + e);
        }
    }
}