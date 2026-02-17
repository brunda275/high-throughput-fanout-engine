package sinks;

public class GrpcSink implements Sink {
    public void send(String record) {
        System.out.println("gRPC Sink -> " + record);
    }
}
