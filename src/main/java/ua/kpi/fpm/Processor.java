package ua.kpi.fpm;

import java.util.Objects;

public class Processor {
    private String model;
    private double clockSpeedGhz;

    public Processor(String model, double clockSpeedGhz) {
        this.model = model;
        this.clockSpeedGhz = clockSpeedGhz;
    }

    public boolean isHighPerformance() {
        return clockSpeedGhz >= 3.0;
    }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }
    public double getClockSpeedGhz() { return clockSpeedGhz; }
    public void setClockSpeedGhz(double clockSpeedGhz) { this.clockSpeedGhz = clockSpeedGhz; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Processor processor = (Processor) o;
        return Double.compare(processor.clockSpeedGhz, clockSpeedGhz) == 0 && Objects.equals(model, processor.model);
    }

    @Override
    public int hashCode() {
        return Objects.hash(model, clockSpeedGhz);
    }

    @Override
    public String toString() {
        return model + " (" + clockSpeedGhz + " GHz)";
    }
}