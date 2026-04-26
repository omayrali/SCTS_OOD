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
public class DispatchEvent extends SupplyChainEvent {

	private Shipment shipment;

	public DispatchEvent() {
		super();
		setEventType("DispatchEvent");
	}

	public DispatchEvent(int eventId, String timestamp, String description, int responsibleUserId, Shipment shipment) {
		super(eventId, timestamp, description, responsibleUserId);
		this.shipment = shipment;
		setEventType("DispatchEvent");
	}

	public Shipment getShipment() {
		return shipment;
	}

	public void setShipment(Shipment shipment) {
		this.shipment = shipment;
	}
}
