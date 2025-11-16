package com.student.student.management;

import com.student.student.management.dto.Product;

import java.util.*;
import java.util.stream.Collectors;

import static com.student.student.management.StreamsMain.generateProducts;

public class Main {
    static List<Product> products = generateProducts(30);
    //static List<Product> products = new ArrayList<>();


    public static void main(String[] args) {

        //filter  hsdbjs
        //productsPricedMoreThan(10000.00);

        //mapping
        //getNamesOfProducts();

        //sorting using comparator reversed
        //sortProductByPriceHighToLow();

        //limit and skip
        //getTopNProductsByPrice(5);

        //collector
        //products.add(products.get(1));
//        System.out.println(products.size());
//        convertToSet();

        //Collector
        //using set to get distinct prICEDS

//        products.add(products.get(1));
//        products.add(products.get(2));
        // products.add(new Product(41,"abc",0,0,null,"Toys"));
//        System.out.println(products.size());
//        priceRangesAvailable();

        //partition
        //separting products with price range
        //partitionProductByPrice(3000);

        //group by price ranges
        //groupByPriceRange(4000.00);

        //Matching - Any match
//        checkPriceRangeExists(4000);

        //Matching - All match
//        checkRestocking();

        //Matching - none match
//        improperPricing();

        //Statistics
//        salesStatistics();

        //Statistics - count total prods - without using summaryStatistics()
//        getCountODProducts();

        //getting the min proice in product
//        findMinPrice();


        //getting max price
        findMaxPrice();

    }

    private static void findMaxPrice() {
        Optional<Product> max = products.stream()
                .max(Comparator.comparing(Product::getPrice));

        max.ifPresent(product -> System.out.println(product.getPrice() + "Product " + product.getName()));
//        if (true) {
//
//        }
//        else
//        {
//            System.out.println("No Products");
//        }
        System.out.println(max.orElse(new Product()).getPrice());
        //max.orElse(new Product());
    }

    private static void findMinPrice() {
        Optional<Product> min = products.stream()
                .min(Comparator.comparing(Product::getPrice));

        System.out.println(min.get().getPrice());


    }

    private static void getCountODProducts() {
        long countOfProducts = products.stream()
                .count();
        System.out.println(countOfProducts + " products");
    }

    private static void salesStatistics() {
        DoubleSummaryStatistics priceSummaryStatistics = products.stream()
                .mapToDouble(Product::getPrice)
                .summaryStatistics();

        long count = priceSummaryStatistics.getCount();

        System.out.println(priceSummaryStatistics);


    }

    private static void improperPricing() {
        boolean isPricedImporper = products.stream()
                .noneMatch(x -> x.getPrice() <= 0);

        System.out.println(isPricedImporper);
    }

    private static void checkRestocking() {
        boolean isRestockingCompleted = products.stream()
                .allMatch(x -> x.getQuantity() > 0);

        System.out.println(isRestockingCompleted);
    }

    private static void checkPriceRangeExists(int i) {
        boolean exists = products.stream()
                .anyMatch(x -> x.getPrice() >= i);

        System.out.println(exists);
    }

    private static void groupByPriceRange(double v) {
        Map<String, List<Product>> collect = products.stream()
                .collect(Collectors.groupingBy(x -> x.getPrice() > v ? "Expensive" : "Affordable"));

        System.out.println(collect);
    }

    private static void partitionProductByPrice(int i) {
        Map<Boolean, List<Product>> productMap = products.stream()
                .collect(Collectors.partitioningBy(x -> x.getPrice() > i));

        System.out.println(productMap);
    }

    private static void priceRangesAvailable() {
        Set<Double> prices = products.stream()
                .map(Product::getPrice)
                .collect(Collectors.toSet());

        System.out.println(prices.size());
        prices.forEach(System.out::println);
    }

    private static void convertToSet() {
        Set<Product> prdocuts = new HashSet<>(products);

        System.out.println(prdocuts.size());


    }

    private static void getTopNProductsByPrice(int i) {

        List<Product> productList = products.stream()
                .sorted(Comparator.comparing(Product::getPrice).reversed())
                .limit(i)
                .skip(2)
                .toList();

        display("Top " + i + " Prodcuts", productList);
    }

    private static void sortProductByPriceHighToLow() {
        List<Product> productList = products.stream()
                .sorted(Comparator.comparing(Product::getPrice).reversed())
                .toList();

        display("Sorted Products by Price", productList);
    }

    private static void getNamesOfProducts() {

        List<String> productNames = products.stream()
                .map(Product::getName)
                .toList();
        productNames.forEach(System.out::println);

    }

    private static void productsPricedMoreThan(double price) {
        List<Product> productList = products.stream()
                .filter(x -> x.getPrice() > price)
                .toList();
        display("Products priced more than " + price, productList);
    }


    private static void display(String message, List<Product> productList) {
        System.out.println(message);
        productList.forEach(System.out::println);
    }
}
