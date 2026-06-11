import java.util.*;

class DijkstraTournament {

    // -------------------------------
    // Dijkstra's Algorithm
    // -------------------------------
    public static Map<String, Integer> dijkstra(Map<String, Map<String, Integer>> graph, String source) {
        Map<String, Integer> distances = new HashMap<>();
        for (String vertex : graph.keySet()) {
            distances.put(vertex, Integer.MAX_VALUE);
        }
        distances.put(source, 0);

        PriorityQueue<String> pq = new PriorityQueue<>(Comparator.comparingInt(distances::get));
        pq.add(source);

        Set<String> visited = new HashSet<>();

        while (!pq.isEmpty()) {
            String current = pq.poll();
            if (visited.contains(current)) continue;
            visited.add(current);

            for (Map.Entry<String, Integer> neighbor : graph.get(current).entrySet()) {
                String next = neighbor.getKey();
                int weight = neighbor.getValue();
                int newDist = distances.get(current) + weight;

                if (newDist < distances.get(next)) {
                    distances.put(next, newDist);
                    pq.add(next);
                }
            }
        }
        return distances;
    }

    // -------------------------------
    // Athlete Class
    // -------------------------------
    static class Athlete {
        int id;
        String name;
        int score;

        Athlete(int id, String name, int score) {
            this.id = id;
            this.name = name;
            this.score = score;
        }
    }

    // -------------------------------
    // Main Method
    // -------------------------------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Tournament Graph
        Map<String, Map<String, Integer>> graph = new HashMap<>();
        graph.put("TeamA", new HashMap<>());
        graph.put("TeamB", new HashMap<>());
        graph.put("TeamC", new HashMap<>());
        graph.put("TeamD", new HashMap<>());

        graph.get("TeamA").put("TeamB", 4);
        graph.get("TeamA").put("TeamC", 2);
        graph.get("TeamB").put("TeamD", 5);
        graph.get("TeamC").put("TeamB", 1);
        graph.get("TeamC").put("TeamD", 8);

        String sourceTeam = "TeamA";
        Map<String, Integer> shortestPaths = dijkstra(graph, sourceTeam);

        System.out.println("Shortest progression paths from " + sourceTeam + ":");
        for (Map.Entry<String, Integer> entry : shortestPaths.entrySet()) {
            System.out.println(sourceTeam + " → " + entry.getKey() + " = " + entry.getValue());
        }

        // Athlete Ranking
        System.out.print("\nEnter number of athletes: ");
        int n = sc.nextInt();
        List<Athlete> athletes = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter Details of Athlete " + (i + 1));
            System.out.print("Enter Athlete ID: ");
            int id = sc.nextInt();
            sc.nextLine(); // consume newline
            System.out.print("Enter Athlete Name: ");
            String name = sc.nextLine();
            System.out.print("Enter Athlete Score: ");
            int score = sc.nextInt();

            athletes.add(new Athlete(id, name, score));
        }

        // Sort by score descending
        athletes.sort((a, b) -> Integer.compare(b.score, a.score));

        System.out.println("\nATHLETE PERFORMANCE RANKINGS");
        System.out.println("AthleteID | Name   | Score");
        for (Athlete athlete : athletes) {
            System.out.println(athlete.id + " | " + athlete.name + " | " + athlete.score);
        }

        sc.close();
    }
}
