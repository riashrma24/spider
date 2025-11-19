import java.io.FileWriter;
import java.io.IOException;

public class PageStore {

    public void save(String url, String text) {
        try {
            String safeName = url.replaceAll("[^a-zA-Z0-9]", "_");
            FileWriter fw = new FileWriter("data/" + safeName + ".txt");

            fw.write("URL: " + url + "\n\n");
            fw.write(text);
            fw.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

