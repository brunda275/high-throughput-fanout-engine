package sinks;

public class RestSink implements Sink {
    public void send(String record) {
        System.out.println("REST Sink -> " + record);
    }
}
