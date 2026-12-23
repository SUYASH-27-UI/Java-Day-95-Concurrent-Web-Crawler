
import java.util.*;
import java.util.concurrent.*;

public class Main {

    static Map<String, List<String>> websiteGraph =
        new HashMap<>();

    static {
        websiteGraph.put("home.com",
            Arrays.asList("about.com", "blog.com", "shop.com"));

        websiteGraph.put("about.com",
            Arrays.asList("team.com", "home.com"));

        websiteGraph.put("blog.com",
            Arrays.asList("news.com", "home.com"));

        websiteGraph.put("shop.com",
            Arrays.asList("products.com"));

        websiteGraph.put("team.com",
            Arrays.asList("home.com"));

        websiteGraph.put("news.com",
            Arrays.asList("blog.com"));

        websiteGraph.put("products.com",
            Arrays.asList("shop.com"));
    }

    static class CrawlerTask implements Callable<List<String>> {

        private final String url;

        CrawlerTask(String url) {
            this.url = url;
        }

        @Override
        public List<String> call() throws Exception {

            System.out.println(
                Thread.currentThread().getName()
                + " crawling: " + url
            );

            // Simulate page loading
            Thread.sleep(500);

            return websiteGraph.getOrDefault(
                url, Collections.emptyList()
            );
        }
    }

    public static void main(String[] args)
            throws Exception {

        ExecutorService executor =
            Executors.newFixedThreadPool(3);

        Queue<String> pendingUrls =
            new LinkedList<>();

        Set<String> visitedUrls =
            new LinkedHashSet<>();

        pendingUrls.add("home.com");

        System.out.println("WEB CRAWLER STARTED");
        System.out.println("-------------------------");

        try {
            while (!pendingUrls.isEmpty()) {

                List<Future<List<String>>> futures =
                    new ArrayList<>();

                List<String> currentBatch =
                    new ArrayList<>();

                // Collect URLs for concurrent crawling
                while (!pendingUrls.isEmpty()) {

                    String url = pendingUrls.poll();

                    if (visitedUrls.add(url)) {
                        currentBatch.add(url);

                        futures.add(
                            executor.submit(
                                new CrawlerTask(url)
                            )
                        );
                    }
                }

                // Collect discovered links
                for (int i = 0; i < futures.size(); i++) {

                    List<String> links =
                        futures.get(i).get();

                    System.out.println(
                        "Found " + links.size()
                        + " links on " + currentBatch.get(i)
                    );

                    for (String link : links) {
                        if (!visitedUrls.contains(link)
                                && !pendingUrls.contains(link)) {
                            pendingUrls.add(link);
                        }
                    }
                }
            }

        } finally {
            executor.shutdown();
        }

        System.out.println("\nCRAWLING COMPLETED");
        System.out.println("-------------------------");
        System.out.println(
            "Total websites visited: " + visitedUrls.size()
        );

        for (String url : visitedUrls) {
            System.out.println(url);
        }
    }
}
