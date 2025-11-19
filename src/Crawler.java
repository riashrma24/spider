import org.jsoup.*;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.util.*;
import java.util.concurrent.*;

public class Crawler {

    private ExecutorService executor;
    private Set<String> visited = Collections.synchronizedSet(new HashSet<>());
    private UrlQueue queue = new UrlQueue();
    private RobotsChecker robotsChecker = new RobotsChecker();
    private PageStore store = new PageStore();

    private int maxDepth;
    private long delay = 1000; // 1 request per second

    public Crawler(String startUrl, int maxDepth, int threads) {
        this.maxDepth = maxDepth;
        executor = Executors.newFixedThreadPool(threads);
        queue.add(startUrl, 0);
    }

    public void start() {
        while (!queue.isEmpty()) {
            UrlNode node = queue.poll();
            if (node == null) continue;

            executor.submit(() -> crawlUrl(node));
        }

        executor.shutdown();
    }

    private void crawlUrl(UrlNode node) {
        String url = node.url;
        int depth = node.depth;

        if (depth > maxDepth) return;
        if (visited.contains(url)) return;
        if (!robotsChecker.isAllowed(url)) return;

        visited.add(url);

        try {
            Thread.sleep(delay); // rate limiting

            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0")
                    .timeout(6000)
                    .get();

            System.out.println("Crawled: " + url);

            store.save(url, doc.text()); // save page data

            Elements links = doc.select("a[href]");
            for (Element a : links) {
                String next = a.absUrl("href");
                if (!next.isEmpty() && !visited.contains(next)) {
                    queue.add(next, depth + 1);
                }
            }

        } catch (Exception e) {
            // ignore
        }
    }
}

