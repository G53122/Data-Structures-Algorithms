class Main {
  public static void main(String[] args) {
    // 1. Define the vertices (buildings) based on the campus map
    String[] vertices = {"Liberal Arts", "Student Services", "Health Careers & Sciences", 
      "Health Technologies Center", "Recreation Center", "Technology Learning Center", 
      "Business & Technology", "Theatre"};

    // 2-Define Edges
    int[][] edges = {
      {0, 1}, {1, 2}, {2, 3}, {3, 4}, {4, 5}, {5, 6}, {6, 7}, {7, 0},
      {0, 7}, {7, 6}, {6, 5}, {5, 4}, {4, 3}, {3, 2}, {2, 1}, {1, 0}
    };

    // 3. Create the graph (name "graph") using the vertices and edges.
    Graph<String> graph = new UnweightedGraph<>(vertices, edges);

    // 4. Perform a depth-first search (name "dfs")(DFS) starting from the "Business & Technology" building
    UnweightedGraph<String>.SearchTree dfs = 
    graph.dfs(graph.getIndex("Business & Technology"));

    // 5. Retrieve and print the search order of the DFS traversal
    java.util.List<Integer> searchOrders = dfs.getSearchOrder();
    System.out.println(dfs.getNumberOfVerticesFound() + " vertices are searched in this DFS order: ");
    for (int i = 0; i < searchOrders.size(); i++) 
      System.out.println(graph.getVertex(searchOrders.get(i)) + " ");

    // 6. Print the parent-child relationships for each vertex during the DFS traversal
    for (int i = 0; i < searchOrders.size(); i++)
      if (dfs.getParent(i) != -1)
        System.out.println("parent of " + graph.getVertex(i) + " is " + graph.getVertex(dfs.getParent(i)));

    // 7. Call the printPath method (assuming this method exists in the UnweightedGraph class)
    dfs.printPath(graph.getIndex("Health Technologies Center"));
    dfs.printPath(graph.getIndex("Student Services"));
    dfs.printPath(graph.getIndex("Recreation Center"));

    // 8. Call printTree() to print the entire DFS tree (assuming this method exists in the UnweightedGraph class)
    dfs.printTree();

}
}
