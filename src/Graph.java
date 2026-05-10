import java.util.LinkedList;
import java.util.Queue;

public class Graph {
        private int V;
        LinkedList<Character> adj [];
        Graph(int nodes) {
            V = nodes;
            this.adj =  new LinkedList [nodes];
            for(int v = 0; v < V; v++) {
                adj [v] = new LinkedList<>();
            }
        }
        public void addEdge(char u, char v) {
            int ui = u - 'A';
            adj[ui].add(v);
        }
        public void printGraph() {
            for(int v = 0; v < V-1; v++) {
                System.out.print("AdjList[" + (char) (v+'A') + "]: ");
                for(int w = 0; w < adj[v].size(); w++) {
                    System.out.print(adj [v].get(w) + " ");
                }
                System.out.println();
            }
        }
    public void dfs() {
        boolean[] visited = new boolean [V];
        for(int v = 0; v < V; v++) {
            if(!visited[v]) {
                visitVertex(v, visited);
            }

        }
    }
    public void bfs(char start) {
        boolean[] visited = new boolean [V];
        int startIdx = start - 'A';
        visited[startIdx] = true;
        Queue<Integer> q = new LinkedList<>();
        q.add(startIdx);
        while(!q.isEmpty()) {
            int u = q.poll();
            System.out.print((char)('A' + u) + " ");
            for(int w = 0; w < adj[u].size(); w++) {
                int neighbor = adj[u].get(w) - 'A';
                if(!visited[neighbor]) {
                    visited [neighbor] = true;
                    q.add(neighbor);
                }
            }
        }
    }
    public void visitVertex(int v, boolean[] visited) {
        visited[v] = true;
        System.out.print((char) (v + 'A') + " ");
        for(int w=0; w < adj [v].size(); w++) {
            int neightbor = adj[v].get(w) - 'A';
            if(! visited [neightbor ]) {
                visitVertex(neightbor, visited);
            }
        }
    }

}
