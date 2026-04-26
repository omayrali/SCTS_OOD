/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.readOnlyInterface;

import entities.Order;

/**
 *
 * @author asus
 */
public class RequestOrderEvent extends SupplyChainEvent {

	private final Order order;

	public RequestOrderEvent(int eventId, String timestamp, String description, int responsibleUserId, Order order) {
		super(eventId, timestamp, description, responsibleUserId);
		this.order = order;
	}

	public Order getOrder() {
		return order;
	}
}
