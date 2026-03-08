package ua.kpi.fpm;

import java.util.Objects;

public class Laptop {
    private String brand;
    private String model;
    private Processor processor;
    private double price;

    public Laptop(String brand, String model, Processor processor, double price) {
        this.brand = brand;
        this.model = model;
        this.processor = processor;
        this.price = price;
    }

    public void applyDiscount(double percent) {
        if (percent < 0 || percent > 100) {
            throw new IllegalArgumentException("Відсоток знижки має бути від 0 до 100");
        }
        this.price -= this.price * (percent / 100.0);
    }

    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public Processor getProcessor() { return processor; }
    public void setProcessor(Processor processor) { this.processor = processor; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Laptop laptop = (Laptop) o;
        return Double.compare(laptop.price, price) == 0 && Objects.equals(brand, laptop.brand) && Objects.equals(model, laptop.model) && Objects.equals(processor, laptop.processor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, model, processor, price);
    }

    @Override
    public String toString() {
        return brand + " " + model + " | CPU: " + processor.toString() + " | Price: $" + price;
    }
}