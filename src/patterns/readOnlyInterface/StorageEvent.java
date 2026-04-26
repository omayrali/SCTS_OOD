/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.readOnlyInterface;

import entities.Warehouse;

/**
 *
 * @author Omayr
 */
public class StorageEvent extends SupplyChainEvent {

	private final Warehouse warehouse;

	public StorageEvent(int eventId, String timestamp, String description, int responsibleUserId, Warehouse warehouse) {
		super(eventId, timestamp, description, responsibleUserId);
		this.warehouse = warehouse;
	}

	public Warehouse getWarehouse() {
		return warehouse;
	}
}
