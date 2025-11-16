package com.student.student.management;

import com.student.student.management.dto.Product;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class StreamsMain {
    static List<Product> products = generateProducts(30);;
    public static void main(String[] args) {

       // products.forEach(System.out::println);
       // outOfStock();
       // productsInRange(7000,100000);
        //sortByPrice();
        //sortByNameAndPrice();
        groupByCategory();

    }



    private static void groupByCategory() {
       var collect = products.stream()
                //.filter(x->x.getCategory().equals("Toys"))
                .collect(Collectors.groupingBy(Product::getCategory,Collectors.counting())
                );
        collect.forEach((k,v)->{
            System.out.println("Category " + k +" Count = "+v);
            //display(v);
        });
    }

    private static void sortByNameAndPrice() {
        List<Product> sortedProducts = products.stream()
                .sorted(Comparator.comparing(Product::getCategory)
                        .thenComparing(Product::getName))
                .toList();

        display(sortedProducts);
    }


    private static void sortByPrice() {
        var sortedByPrice = products.stream()
                .sorted(Comparator.comparing(Product::getPrice)
                        .reversed())
                .toList();
        display(sortedByPrice);
    }

    private static void display(List<Product> productList) {
        productList.forEach(System.out::println);
    }

    private static void productsInRange(double min, double max) {
        var inRangeProducts = products.stream()
                .filter(x-> x.getPrice()>min)
                .filter(x->x.getPrice()<max)
                .toList();
        inRangeProducts.forEach(System.out::println);
    }

    public static void outOfStock(){
        var outOfStockProducts = products.stream().filter(x->x.getQuantity()<10).toList();
        outOfStockProducts.forEach(System.out::println);
    }





    public static List<Product> generateProducts(int count) {
        List<Product> products = new ArrayList<>();
        Random random = new Random();

        String[] categories = {"Electronics", "Clothing", "Books", "Toys", "Groceries"};
        String[] names = {"Laptop", "Phone", "Shirt", "Pants", "Book", "Toy Car", "Headphones", "Shoes", "Watch", "Camera"};

        for (int i = 1; i <= count; i++) {
            String name = names[random.nextInt(names.length)] + " " + i;
            double price = 10 + (5000 - 10) * random.nextDouble(); // between 10 and 5000
            int quantity = random.nextInt(100) + 1; // 1 to 100
            LocalDate date = LocalDate.now().minusDays(random.nextInt(365)); // random date in last year
            String category = categories[random.nextInt(categories.length)];

            Product product = new Product(i, name, price, quantity, date, category);
            products.add(product);
        }

        return products;
    }


}
