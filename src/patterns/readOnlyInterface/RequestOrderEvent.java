package patterns.readOnlyInterface;

import entities.Order;

public class RequestOrderEvent extends SupplyChainEvent {

    private Order order;

    public RequestOrderEvent() {
        super();
        setEventType("RequestOrderEvent");
    }

    public RequestOrderEvent(int eventId, String timestamp, String description, int responsibleUserId, Order order) {
        super(eventId, timestamp, description, responsibleUserId);
        this.order = order;
        setEventType("RequestOrderEvent");
    }

    public Order getOrder() {
        return order;
    }

    public void setOrder(Order order) {
        this.order = order;
    }
}
