package Paxos.basic;

public class Main {
    public static void main(String[] args) {

        // initialize environment
        Server.init(0.1, 0.1, 0.5, 0L);

        // create cluster
        Server s1 = new Server();
        Server s2 = new Server();
        Server s3 = new Server();

        // run one simple message exchange
        Message m1 = new Message(s1.getId(), s2.getId(), "TEST", "hello");
        s1.send(m1);

        Message m2 = new Message(s2.getId(), s3.getId(), "TEST", "world");
        s2.send(m2);

        // advance simulation
        System.err.println("1 tick");
        Server.tickAll();
        System.err.println("2 tick");
        Server.tickAll();
        System.err.println("3 tick");
        Server.tickAll();
        System.err.println("4 tick");
        Server.tickAll();
        System.err.println("5 tick");
        Server.tickAll();
    }
}
