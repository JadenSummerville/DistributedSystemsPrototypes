package Paxos.basic;

import java.util.Random;

public class Server {
    protected final int ID;
    protected static int numOfServers = 0;
    protected static java.util.Map<Integer, Server> registry = new java.util.HashMap<>();
    private java.util.List<Message> inbox = new java.util.ArrayList<>();

    private static double crashRate;
    private static double dropRate;
    private static double deliveryRate;
    private static Random random;

    private boolean alive = true;

    public static void init(double crash, double drop, double delivery, long seed) {
        crashRate = crash;
        dropRate = drop;
        deliveryRate = delivery;
        random = new Random(seed);
    }

    public Server()
    {
        this.ID = numOfServers;
        registry.put(ID, this);
        numOfServers++;
    }
    public void send(Message msg) {
    if (!alive) return;

    if (random.nextDouble() < dropRate) return;

    Server target = registry.get(msg.toId);
    if (target != null) {
        target.inbox.add(msg);
    }
    else {
        throw new IllegalArgumentException("No target to message.");
    }
}
    public void tick() {
        if (!alive) return;
        if (random.nextDouble() < crashRate) {
            alive = false;
            return;
        }

        java.util.List<Message> delivered = new java.util.ArrayList<>();

        for (Message msg : inbox) {
            if (random.nextDouble() < deliveryRate) { // visibility chance per tick
                receive(msg);
                delivered.add(msg);
            }
        }

        inbox.removeAll(delivered);
    }
    public static void tickAll() {
        for (Server s : registry.values()) {
            s.tick();
        }
    }
    public void receive(Message msg) {
        if (!alive) return;
        execute(msg);
    }
    protected void execute(Message msg) {
        System.err.println("Message read: " + msg.toString() + " on server " + this.ID);
    }
    public int getId() {
        return ID;
    }
}