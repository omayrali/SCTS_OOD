/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.readOnlyInterface;

/**
 *
 * @author Omayr
 */
public class SupplyChainEvent implements ISupplyChainEvent {

	private final int eventId;
	private final String timestamp;
	private final String description;
	private final int responsibleUserId;

	public SupplyChainEvent(int eventId, String timestamp, String description, int responsibleUserId) {
		this.eventId = eventId;
		this.timestamp = timestamp;
		this.description = description;
		this.responsibleUserId = responsibleUserId;
	}

	@Override
	public int getEventId() {
		return eventId;
	}

	@Override
	public String getTimestamp() {
		return timestamp;
	}

	@Override
	public String getDescription() {
		return description;
	}

	@Override
	public int getResponsibleUserId() {
		return responsibleUserId;
	}

	@Override
	public String getEventType() {
		return getClass().getSimpleName();
	}
}
