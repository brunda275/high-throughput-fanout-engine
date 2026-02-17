package producer;

import java.io.*;
import java.util.function.Consumer;

public class Producer {

    public static void streamFile(String path, Consumer<String> handler) throws Exception {
        BufferedReader br = new BufferedReader(new FileReader(path));
        String line;

        while((line = br.readLine()) != null) {
            handler.accept(line);
        }
        br.close();
    }
}
