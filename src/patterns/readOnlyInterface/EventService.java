/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patterns.readOnlyInterface;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author Omayr
 */
public class EventService {

	private List<ISupplyChainEvent> events;

	public EventService() {
		this.events = new ArrayList<>();
	}

	public List<ISupplyChainEvent> getEvents() {
		return events;
	}

	public void setEvents(List<ISupplyChainEvent> events) {
		this.events = events;
	}

	public void addEvent(ISupplyChainEvent event) {
		if (event != null) {
			events.add(event);
		}
	}

	public List<ISupplyChainEvent> getAllEvents() {
		return Collections.unmodifiableList(new ArrayList<>(events));
	}

	public List<ISupplyChainEvent> getEventsByType(String eventType) {
		if (eventType == null || eventType.isBlank()) {
			return Collections.emptyList();
		}

		List<ISupplyChainEvent> result = new ArrayList<>();
		for (ISupplyChainEvent event : events) {
			if (event.getEventType().equalsIgnoreCase(eventType)) {
				result.add(event);
			}
		}
		return Collections.unmodifiableList(result);
	}

	public ISupplyChainEvent getEventById(int eventId) {
		for (ISupplyChainEvent event : events) {
			if (event.getEventId() == eventId) {
				return event;
			}
		}
		return null;
	}
}
