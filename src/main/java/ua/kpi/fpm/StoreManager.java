package ua.kpi.fpm;

import java.io.BufferedReader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StoreManager {
    private List<Laptop> laptops = new ArrayList<>();

    public void addLaptop(Laptop laptop) {
        laptops.add(laptop);
    }

    public List<Laptop> getLaptops() {
        return laptops;
    }

    public void sortLaptopsByPriceDesc() {
        laptops.sort(Comparator.comparingDouble(Laptop::getPrice).reversed());
    }

    public void exportToCsv(Writer writer) throws Exception {
        sortLaptopsByPriceDesc();
        writer.write("Brand,Model,ProcessorModel,ClockSpeed,Price\n");
        for (Laptop laptop : laptops) {
            writer.write(String.format("%s,%s,%s,%.2f,%.2f\n",
                    laptop.getBrand(), laptop.getModel(),
                    laptop.getProcessor().getModel(),
                    laptop.getProcessor().getClockSpeedGhz(),
                    laptop.getPrice()));
        }
    }

    public void importFromCsv(BufferedReader reader) throws Exception {
        laptops.clear();
        String line = reader.readLine();
        while ((line = reader.readLine()) != null) {
            String[] parts = line.split(",");
            if (parts.length == 5) {
                Processor p = new Processor(parts[2], Double.parseDouble(parts[3]));
                Laptop l = new Laptop(parts[0], parts[1], p, Double.parseDouble(parts[4]));
                laptops.add(l);
            }
        }
    }
}