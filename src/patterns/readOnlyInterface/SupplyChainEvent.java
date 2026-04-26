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

	private int eventId;
	private String timestamp;
	private String description;
	private int responsibleUserId;
	private String eventType;

	public SupplyChainEvent() {
		this.eventType = getClass().getSimpleName();
	}

	public SupplyChainEvent(int eventId, String timestamp, String description, int responsibleUserId) {
		this.eventId = eventId;
		this.timestamp = timestamp;
		this.description = description;
		this.responsibleUserId = responsibleUserId;
		this.eventType = getClass().getSimpleName();
	}

	@Override
	public int getEventId() {
		return eventId;
	}

	public void setEventId(int eventId) {
		this.eventId = eventId;
	}

	@Override
	public String getTimestamp() {
		return timestamp;
	}

	public void setTimestamp(String timestamp) {
		this.timestamp = timestamp;
	}

	@Override
	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	@Override
	public int getResponsibleUserId() {
		return responsibleUserId;
	}

	public void setResponsibleUserId(int responsibleUserId) {
		this.responsibleUserId = responsibleUserId;
	}

	@Override
	public String getEventType() {
		return eventType;
	}

	public void setEventType(String eventType) {
		this.eventType = eventType;
	}
}
