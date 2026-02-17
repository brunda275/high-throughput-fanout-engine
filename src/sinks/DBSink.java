package sinks;

public class DBSink implements Sink {
    public void send(String record) {
        System.out.println("DB Sink -> " + record);
    }
}
