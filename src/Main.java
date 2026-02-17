import producer.Producer;
import orchestrator.Orchestrator;

public class Main {

    public static void main(String[] args) throws Exception {

        Orchestrator orch = new Orchestrator();

        Producer.streamFile("data.txt", record -> {
            orch.process(record);
        });

        orch.shutdown();
    }
}
