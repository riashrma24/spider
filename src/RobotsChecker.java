import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.URL;
import java.util.HashSet;
import java.util.Set;

public class RobotsChecker {

    private Set<String> disallowed = new HashSet<>();

    public boolean isAllowed(String urlString) {
        try {
            URL url = new URL(urlString);
            String host = url.getProtocol() + "://" + url.getHost();
            fetchRobots(host);

            for (String dis : disallowed) {
                if (urlString.startsWith(host + dis))
                    return false;
            }
        } catch (Exception ignored) {}

        return true;
    }

    private void fetchRobots(String host) {
        if (!disallowed.isEmpty()) return;

        try {
            URL robotsUrl = new URL(host + "/robots.txt");
            BufferedReader br = new BufferedReader(
                new InputStreamReader(robotsUrl.openStream())
            );

            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("Disallow:")) {
                    String path = line.replace("Disallow:", "").trim();
                    disallowed.add(path);
                }
            }

        } catch (Exception ignored) {}
    }
}

