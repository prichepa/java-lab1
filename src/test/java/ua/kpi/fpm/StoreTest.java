package ua.kpi.fpm;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.BufferedReader;
import java.io.Writer;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class StoreTest {

    private Processor cpu;
    private Laptop laptop;
    private StoreManager manager;

    @BeforeEach
    void setUp() {
        cpu = new Processor("Intel N6000", 1.1);
        laptop = new Laptop("ASUS", "X415KA", cpu, 400.0);
        manager = new StoreManager();
    }

    @Test
    void testProcessorLowPerformance() {
        assertFalse(cpu.isHighPerformance());
    }

    @Test
    void testProcessorHighPerformance() {
        Processor fastCpu = new Processor("Core i9", 3.5);
        assertTrue(fastCpu.isHighPerformance());
    }

    @Test
    void testApplyDiscountValid() {
        laptop.applyDiscount(10);
        assertEquals(360.0, laptop.getPrice());
    }

    @Test
    void testApplyDiscountInvalid() {
        Exception exception = assertThrows(IllegalArgumentException.class, () -> {
            laptop.applyDiscount(150);
        });
        assertEquals("Відсоток знижки має бути від 0 до 100", exception.getMessage());
    }

    @Test
    void testSortByPriceDesc() {
        manager.addLaptop(new Laptop("Cheap", "Model1", cpu, 200.0));
        manager.addLaptop(new Laptop("Expensive", "Model2", cpu, 1000.0));
        manager.sortLaptopsByPriceDesc();
        assertEquals("Expensive", manager.getLaptops().get(0).getBrand());
    }

    @Test
    void testEqualsAndHashCode() {
        Laptop laptop2 = new Laptop("ASUS", "X415KA", new Processor("Intel N6000", 1.1), 400.0);
        assertEquals(laptop, laptop2);
        assertEquals(laptop.hashCode(), laptop2.hashCode());
    }

    @Test
    void testExportToCsvWithMock() throws Exception {
        manager.addLaptop(laptop);
        Writer mockWriter = mock(Writer.class);

        manager.exportToCsv(mockWriter);

        verify(mockWriter).write("Brand,Model,ProcessorModel,ClockSpeed,Price\n");
        verify(mockWriter).write(contains("ASUS,X415KA,Intel N6000,1.10,400.00\n"));
    }

    @Test
    void testImportFromCsvWithMock() throws Exception {
        BufferedReader mockReader = mock(BufferedReader.class);

        when(mockReader.readLine())
                .thenReturn("Brand,Model,ProcessorModel,ClockSpeed,Price")
                .thenReturn("Dell,Latitude 3120,Intel N6000,1.1,350.0")
                .thenReturn(null);

        manager.importFromCsv(mockReader);

        assertEquals(1, manager.getLaptops().size());
        assertEquals("Latitude 3120", manager.getLaptops().get(0).getModel());
    }

    @Test
    void testImportEmptyCsv() throws Exception {
        BufferedReader mockReader = mock(BufferedReader.class);
        when(mockReader.readLine()).thenReturn("Brand...").thenReturn(null);

        manager.importFromCsv(mockReader);
        assertTrue(manager.getLaptops().isEmpty());
    }
}