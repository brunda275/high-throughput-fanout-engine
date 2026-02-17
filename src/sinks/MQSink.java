package sinks;

public class MQSink implements Sink {
    public void send(String record) {
        System.out.println("MQ Sink -> " + record);
    }
}
