package patterns.readOnlyInterface;

public class RequestOrderEvent extends SupplyChainEvent {

    private final Integer orderId;
    private final boolean fulfilled;

    public RequestOrderEvent(int eventId, String timestamp, String description, int responsibleUserId, Integer orderId, boolean fulfilled) {
        super(eventId, timestamp, description, responsibleUserId, "RequestOrder");
        this.orderId = orderId;
        this.fulfilled = fulfilled;
    }

    public Integer getOrderId() {
        return orderId;
    }

    public boolean isFulfilled() {
        return fulfilled;
    }
}
