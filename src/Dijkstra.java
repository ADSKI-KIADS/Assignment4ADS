import java.util.*;

public class Dijkstra {

    private final Map<String, List<int[]>> graph = new LinkedHashMap<>();
    private final List<String> cities;

    public Dijkstra(List<String> cities) {
        this.cities = cities;
        for (String c : cities) graph.put(c, new ArrayList<>());
    }


    public void addEdge(String u, String v, int w) {
        int ui = cities.indexOf(u), vi = cities.indexOf(v);
        graph.get(u).add(new int[]{vi, w});
        graph.get(v).add(new int[]{ui, w});
    }

    public int[][] dijkstra(String source) {
        int n = cities.size();
        int[] dist = new int[n];
        int[] prev = new int[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);

        int src = cities.indexOf(source);
        dist[src] = 0;

        PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        pq.offer(new int[]{0, src});


        while (!pq.isEmpty()) {
            int[] cur = pq.poll();
            int d = cur[0], u = cur[1];
            if (d > dist[u]) continue;


            for (int[] edge : graph.get(cities.get(u))) {
                int v = edge[0], w = edge[1];
                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    prev[v] = u;
                    pq.offer(new int[]{dist[v], v});
                }
            }
        }
        return new int[][]{dist, prev};
    }


    public List<String> path(int[] prev, String source, String target) {
        LinkedList<String> p = new LinkedList<>();
        int idx = cities.indexOf(target);
        while (idx != -1) {
            p.addFirst(cities.get(idx));
            idx = prev[idx];
        }
        if (!p.getFirst().equals(source)) return Collections.emptyList();
        return p;
    }


}
