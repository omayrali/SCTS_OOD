package services;

import entities.Good;
import entities.InventoryItem;
import entities.Shipment;
import org.junit.Test;
import static org.junit.Assert.*;
import patterns.strategy.AirShipping;

public class ReportServiceTest {

    @Test
    public void generateTextReport_formatsTabularData() {
        String data = "ID\tType\tTimestamp\tDescription\tShipment ID\tWarehouse ID\n"
                + "1\tDispatch\t2026-04-29 18:30:00\tGoods sent\t10\t3";

        String report = new ReportService().generateTextReport(data);

        assertTrue(report.startsWith("=== Report (Text) ==="));
        assertTrue(report.contains("ID"));
        assertTrue(report.contains("Dispatch"));
        assertTrue(report.contains("Shipment ID"));
    }

    @Test
    public void inventoryItem_addItem_increasesQuantity() {
        InventoryItem target = new InventoryItem(1, 10, new Good(100), null);
        InventoryItem incoming = new InventoryItem(2, 5, new Good(100), null);

        target.addItem(incoming);

        assertEquals(15, target.getQuantity());
    }

    @Test
    public void shipment_calculateCost_usesSelectedStrategy() {
        Shipment shipment = new Shipment();
        shipment.setShippingStrategy(new AirShipping());

        float cost = shipment.calculateCost();
        String eta = shipment.estimateDeliveryTime();

        assertEquals(500.0f, cost, 0.0f);
        assertEquals("2 days", eta);
    }
}
