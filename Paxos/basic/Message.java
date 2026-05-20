package Paxos.basic;

public class Message<T> {

    public final int fromId;
    public final int toId;
    public final String type;
    public final Object payload;

    public Message(int fromId, int toId, String type, T payload) {
        this.fromId = fromId;
        this.toId = toId;
        this.type = type;
        this.payload = payload;
    }
    @Override
    public String toString() {
        return "Message{" +
                "fromId=" + fromId +
                ", toId=" + toId +
                ", type='" + type + '\'' +
                ", payload=" + payload +
                '}';
    }
}