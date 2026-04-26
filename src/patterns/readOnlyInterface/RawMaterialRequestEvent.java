/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.readOnlyInterface;

import entities.RawMaterial;

/**
 *
 * @author Omayr
 */
public class RawMaterialRequestEvent extends SupplyChainEvent {

	private final RawMaterial materialRequested;
	private final int quantityRequested;

	public RawMaterialRequestEvent(int eventId, String timestamp, String description, int responsibleUserId,
			RawMaterial materialRequested, int quantityRequested) {
		super(eventId, timestamp, description, responsibleUserId);
		this.materialRequested = materialRequested;
		this.quantityRequested = quantityRequested;
	}

	public RawMaterial getMaterialRequested() {
		return materialRequested;
	}

	public int getQuantityRequested() {
		return quantityRequested;
	}
}
