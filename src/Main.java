import java.util.Arrays;
import java.util.List;

public class Main {
    /* Task1
    dfs(A) "mark and visit A"

      dfs(C) "mark and visit C"
      chek A "marked so skip"

         dfs(B)
         chek A "marked so skip"
         chek C "marked so skip"

            dfs(E) " mark and visit"

               dfs(G) "mark and visit"

                  dfs(F) "mark and visit"
                  chek G "marked so skip"
                  chek E "marked so skip"
                  F done

               chek B "marked so skip"
               G done

            chek B "marked so skip"
            E done

         chek G "marked so skip"
         B done

         dfs(D)
         chek C "marked so skip"
         chek A "marked so skip"
         D done

      C done
    chek B "marked so skip"
    chek D "marked so skip"

     */
    /* Task 2
    Put A in queue
    Removes A from the queue and puts
    its adjacent vertices C, B, and D on
    the queue, marking each and setting
    the edgeTo[] entry for each to A.

    Removes C from the queue, checks
    its adjacent vertices A, B and D, which
    are marked

    Removes B from the queue an
    checks its adjacent vertices A and C,
    which are marked, and puts its adjacent
    vertices E and G on the queue, marking each and setting the edgeTo[]
    entry for each to B.

    Removes D from the queue and
    checks its adjacent vertices C and A,
    which are marked.

    Removes E from the queue an
    checks its adjacent vertices B and G,
    which are marked, and puts its adjacent
    vertic F on the queue, marking each and setting the edgeTo[]
    entry for each to E.

     Removes G from the queue and
     checks its adjacent vertices F and B
     , which are marked.

     Removes F from the queue and
     checks its adjacent vertices G and E
     , which are marked.


     */
    /* Task4
    Edinburg - Perth - Dundee =160
    Edinburg - Glasgow - Stirling - Peth - Dundee = 220
    Edinburg - Stirling - Peth - Dundee = 150
    Therefore the shortest path from edinburg to Dundee is
     “ Edinburg - Stirling - Peth - Dundee”


     */

    public static void main(String[] args)
    {
        //Task3

        Graph g = new Graph(7);

        g.addEdge('A', 'C');
        g.addEdge('A', 'B');
        g.addEdge('A', 'D');
        g.addEdge('B', 'A');
        g.addEdge('B', 'C');
        g.addEdge('B', 'E');
        g.addEdge('B', 'G');
        g.addEdge('C', 'A');
        g.addEdge('C', 'B');
        g.addEdge('C', 'D');
        g.addEdge('D', 'C');
        g.addEdge('D', 'A');
        g.addEdge('E', 'G');
        g.addEdge('E', 'F');
        g.addEdge('E', 'B');
        g.addEdge('F', 'G');
        g.addEdge('F', 'E');
        g.addEdge('G', 'F');
        g.addEdge('G', 'B');
        g.printGraph();
        g.dfs();
        g.bfs('A');


        // Task5

        List<String> cities = Arrays.asList(
                "Edinburgh", "Glasgow", "Stirling", "Perth", "Dundee"
        );

        Dijkstra d = new Dijkstra(cities);

        d.addEdge("Perth",    "Dundee",    60);
        d.addEdge("Perth",    "Stirling",  40);
        d.addEdge("Perth",    "Edinburgh", 100);
        d.addEdge("Stirling", "Glasgow",   50);
        d.addEdge("Stirling", "Edinburgh", 50);
        d.addEdge("Glasgow",  "Edinburgh", 70);

        System.out.println("Shortest path: Edinburgh → Dundee");
        int[][] result = d.dijkstra("Edinburgh");
        int[] dist = result[0];
        int[] prev = result[1];

        List<String> path = d.path(prev, "Edinburgh", "Dundee");

        System.out.println("Path  : " + String.join(" → ", path));
        System.out.println("Total : " + dist[cities.indexOf("Dundee")] + " miles");
    }
    }
