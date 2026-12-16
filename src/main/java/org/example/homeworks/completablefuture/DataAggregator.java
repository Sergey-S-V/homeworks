package org.example.homeworks.completablefuture;

import java.util.concurrent.CompletableFuture;

public class DataAggregator {

    public static void main(String[] args) {
        DataAggregator dataAggregator = new DataAggregator();
        System.out.println(dataAggregator.aggregateProductInfo("Ноутбук"));
    }

    ProductInfo aggregateProductInfo(String productName) {
        CompletableFuture<Double> price = CompletableFuture
                .supplyAsync(this::fetchPrice)
                .exceptionally(e -> 0.0);
        CompletableFuture<String> description = CompletableFuture
                .supplyAsync(this::fetchDescription)
                .exceptionally(e -> "Нет данных");
        CompletableFuture<Double> rating = CompletableFuture
                .supplyAsync(this::fetchRating)
                .exceptionally(e -> 0.0);
        CompletableFuture.allOf(price, description, rating).join();

        return new ProductInfo(
                productName,
                price.join(),
                description.join(),
                rating.join()
        );
    }

    private double fetchPrice() {
        request();
        return 999.99;
    }

    private String fetchDescription() {
        request();
        return "Описание ноутбука";
    }

    private double fetchRating() {
        request();
        return 4.0;
    }

    private void request() {
        try {
            Thread.sleep(1000 + (int) (Math.random() * 2000));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }

        if (Math.random() < 0.2) {
            throw new RuntimeException();
        }
    }
}