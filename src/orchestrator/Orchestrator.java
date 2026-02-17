package orchestrator;

import sinks.*;
import transform.Transformer;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.List;

public class Orchestrator {

    ExecutorService pool = Executors.newFixedThreadPool(4);

    List<Sink> sinks = List.of(
        new RestSink(),
        new GrpcSink(),
        new MQSink(),
        new DBSink()
    );

    public void process(String record) {
        String transformed = Transformer.transform(record);

        for(Sink s : sinks) {
            pool.submit(() -> s.send(transformed));
        }
    }

    public void shutdown() {
        pool.shutdown();
    }
}
