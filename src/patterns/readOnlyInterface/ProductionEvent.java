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

	private Batch batch;

	public ProductionEvent() {
		super();
		setEventType("ProductionEvent");
	}

	public ProductionEvent(int eventId, String timestamp, String description, int responsibleUserId, Batch batch) {
		super(eventId, timestamp, description, responsibleUserId);
		this.batch = batch;
		setEventType("ProductionEvent");
	}

	public Batch getBatch() {
		return batch;
	}

	public void setBatch(Batch batch) {
		this.batch = batch;
	}
}
