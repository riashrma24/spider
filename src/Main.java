public class Main {
    public static void main(String[] args) {
        String startUrl = "https://htmhell.dev/";
        int maxDepth = 3;

        Crawler crawler = new Crawler(startUrl, maxDepth, 10);
        crawler.start();
    }
}

