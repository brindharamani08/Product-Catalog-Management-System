package com.wipro.pcms.service;

import java.util.ArrayList;

import com.wipro.pcms.entity.Product;
import com.wipro.pcms.util.CatalogOperationException;
import com.wipro.pcms.util.ProductExistsException;
import com.wipro.pcms.util.ProductNotFoundException;

public class CatalogService {

    private ArrayList<Product> products;

    public CatalogService(ArrayList<Product> products) {
        this.products = products;
    }

   
    public void addProduct(Product product)
            throws ProductExistsException, CatalogOperationException {

        if (product.getProductName() == null ||
                product.getProductName().trim().isEmpty()) {
            throw new CatalogOperationException("Product name cannot be empty.");
        }

        if (product.getPrice() < 0 || product.getStock() < 0) {
            throw new CatalogOperationException("Price and Stock cannot be negative.");
        }

        for (Product p : products) {
            if (p.getProductId().equals(product.getProductId())) {
                throw new ProductExistsException("Product ID already exists.");
            }
        }

        products.add(product);
        System.out.println("Product Added Successfully.");
    }

    public Product searchProduct(String productId)
            throws ProductNotFoundException {

        for (Product p : products) {
            if (p.getProductId().equals(productId)) {
                return p;
            }
        }

        throw new ProductNotFoundException("Product not found.");
    }


    public void updateProduct(String productId,
                              String newName,
                              double newPrice,
                              int newStock)
            throws ProductNotFoundException, CatalogOperationException {

        if (newName == null || newName.trim().isEmpty()) {
            throw new CatalogOperationException("Product name cannot be empty.");
        }

        if (newPrice < 0 || newStock < 0) {
            throw new CatalogOperationException("Price and Stock cannot be negative.");
        }

        Product product = searchProduct(productId);

        product.setProductName(newName);
        product.setPrice(newPrice);
        product.setStock(newStock);

        System.out.println("Product Updated Successfully.");
    }

    public void deleteProduct(String productId)
            throws ProductNotFoundException {

        Product product = searchProduct(productId);

        products.remove(product);

        System.out.println("Product Deleted Successfully.");
    }

  
    public void displayAllProducts() {

        System.out.println("---------------------------------------------");
        System.out.printf("%-8s %-20s %-10s %-10s%n",
                "ID", "Name", "Price", "Stock");
        System.out.println("---------------------------------------------");

        for (Product p : products) {
            System.out.printf("%-8s %-20s %-10.2f %-10d%n",
                    p.getProductId(),
                    p.getProductName(),
                    p.getPrice(),
                    p.getStock());
        }

        System.out.println("---------------------------------------------");
    }

}