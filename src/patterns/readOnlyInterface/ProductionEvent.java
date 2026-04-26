/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.readOnlyInterface;

import entities.Batch;

/**
 *
 * @author Omayr
 */
public class ProductionEvent extends SupplyChainEvent {

	private final Batch batch;

	public ProductionEvent(int eventId, String timestamp, String description, int responsibleUserId, Batch batch) {
		super(eventId, timestamp, description, responsibleUserId);
		this.batch = batch;
	}

	public Batch getBatch() {
		return batch;
	}
}
