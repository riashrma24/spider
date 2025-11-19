import java.util.LinkedList;
import java.util.Queue;

class UrlNode {
    String url;
    int depth;

    UrlNode(String u, int d) {
        url = u;
        depth = d;
    }
}

public class UrlQueue {
    private Queue<UrlNode> queue = new LinkedList<>();

    public synchronized void add(String url, int depth) {
        queue.add(new UrlNode(url, depth));
    }

    public synchronized UrlNode poll() {
        return queue.poll();
    }

    public synchronized boolean isEmpty() {
        return queue.isEmpty();
    }
}

