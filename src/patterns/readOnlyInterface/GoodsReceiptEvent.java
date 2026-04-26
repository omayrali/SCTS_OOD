/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.readOnlyInterface;

import entities.Shipment;

/**
 *
 * @author Omayr
 */
public class GoodsReceiptEvent extends SupplyChainEvent {

	private final Shipment shipment;

	public GoodsReceiptEvent(int eventId, String timestamp, String description, int responsibleUserId, Shipment shipment) {
		super(eventId, timestamp, description, responsibleUserId);
		this.shipment = shipment;
	}

	public Shipment getShipment() {
		return shipment;
	}
}
