package smartairport.datastructure;

public class CustomGraph{
    
    public static class Edge{ // <--- remember to touch this..
        String toVertex;
        int weight;
        
        public Edge( String toVertex, int weight){
            this.toVertex = toVertex;
            this.weight = weight;
        }
        
        public void setWeight(int weight){
            this.weight = weight;
        }
        
        @Override
        public String toString(){
            return "[" + toVertex + ", " + weight + "]";
        }
    }
    
    public CustomHashMap<String, CustomLinkedList<Edge>> graph = new CustomHashMap<>();
    
    public boolean containsVertex(String vertexName){
        return graph.containsKey(vertexName);
    }
    
    public int addLocation(String vertexName){
        CustomLinkedList<Edge> edgeList = new CustomLinkedList<>();
        
        if(!containsVertex(vertexName)){
            graph.put(vertexName, edgeList);
            return 1;
        }
        else return -1;
    }
    
    public int addRoute(String from, String to, int weight){
        if(containsVertex(from) && containsVertex(to)){
            Edge routeTo = new Edge(to, weight);
            Edge routeBack = new Edge(from, weight);
            
            if(!graph.get(from).contains(routeTo)){
                
                graph.get(from).addLast(routeTo);
                graph.get(to).addLast(routeBack);
                return 1;
            }
            else{
                // Replace the existing weight to this new one
                return 0; // <-- If its replacing a weight the method will return 0
            }
        }
        else return -1;
    }
    
    public void removeLocation(String vertexName){
        graph.remove(vertexName);
        // also remove every vertex that has vertexName in its list.
    }
    
    public void removeRoute(String startVertex, String toVertex){
        Node<Edge> startList = graph.get(startVertex).getHead();
        Node<Edge> toList = graph.get(toVertex).getHead();
        
        Node<Edge> currentStart = startList;
        
        while(currentStart != null){
            if(currentStart.getData().toVertex.equals(toVertex))
                break;
            currentStart = currentStart.getNextNode();
        }
        
        Node<Edge> currentTo = toList;
        while(currentTo != null){
            if(currentTo.getData().toVertex.equals(startVertex))
                break;
            currentTo = currentTo.getNextNode();
        }
        
        if(currentStart != null && currentTo != null ){
            graph.get(startVertex).remove(currentStart.getData());
            graph.get(toVertex).remove(currentTo.getData());
        }
        
    }
    
    @Override
    public String toString(){
        String text = "\n===== Graph Adjacency List =====\n";
        
        for(int i = 0; i < graph.bucket.length; i++){
            if(graph.bucket[i] != null){
                Node<CustomHashMap.Entry<String, CustomLinkedList<Edge>>>   // Dont mind both of this
                        head = graph.bucket[i].getHead();                   // its just a type of variable
                                                                            // that is pulled from another
                Node<CustomHashMap.Entry<String, CustomLinkedList<Edge>>>   // class.
                        current = head;

                

                while(current != null){
                    text += "[" + current.getData().key + "]:" + 
                            current.getData().value.toString() + "\n"; 
                    current = current.getNextNode();
                }
            }
        }
        
        return text;
    }
    
    public CustomLinkedList<String> shortestPath(String from, String to){
        CustomLinkedList<String> path = new CustomLinkedList<>();
        if(!graph.containsKey(from) || !graph.containsKey(to)){
            if(!graph.containsKey(from)) System.out.println("Start Location Not Found!");
            if(!graph.containsKey(to)) System.out.println("End Location Not Found!");
            return path;
        }
        
        CustomHashMap<String, Integer> distanceFrom = new CustomHashMap<>(); // This key is the vertex, this value is the sum of distance. (e.g (Start, 0) if to the next route take x minutes next entry is (vertexAfterStart, 0 + x)) 
        CustomHashMap<String, String> prevVertex = new CustomHashMap<>(); // This key is the current vertex, the value is the vertex before current.
        CustomLinkedList<String> found = new CustomLinkedList<>(); // Each node is a vertex. This is used to monitor every available vertex.
        CustomLinkedList<String> visited = new CustomLinkedList<>(); // Each node is a vertex. Used to monitor if the vertex is already visited.
        
        found.addFirst(from);
        distanceFrom.put(from, 0);
        prevVertex.put(from, null);
            
        while(true){ // Only stops on break command
            String closestUnvisited = null; // To simply see this as the previous vertex.

            for (Node<String> n = found.getHead(); n != null; n = n.getNextNode()) {
                String vertex = n.getData();

                if (!visited.contains(vertex) && (closestUnvisited == null || distanceFrom.get(vertex) < distanceFrom.get(closestUnvisited)))
                    /* First condition is if the vertex is not visited. Second condition is when the closest unvisited vertex in not 
                    yet defined OR the current vertex is closer to the target than the previous vertex (The context here is if the 
                    "Closest Unvisited Vertex" is set by a vertex.
                    */
                    closestUnvisited = vertex;
            }
            
            if(closestUnvisited == null || closestUnvisited.equals(to)) break; // If current stays null that means that found is empty.      
            visited.addLast(closestUnvisited);

            CustomLinkedList<Edge> edges = graph.get(closestUnvisited); // "edges" is the Linkedlist of connections that the vertex "closestUnvisited" has.
            if(edges == null) continue;

            
            for(Node<Edge> edge = edges.getHead(); edge != null; edge = edge.getNextNode()){
                String vertex = edge.getData().toVertex;
                if(visited.contains(vertex)) continue;

                int totalDistance = distanceFrom.get(closestUnvisited) +  edge.getData().weight;

                if (!distanceFrom.containsKey(vertex)){
                    found.addLast(vertex);
                    distanceFrom.put(vertex, totalDistance);
                    prevVertex.put(vertex, closestUnvisited);
                }
                else if(totalDistance < distanceFrom.get(vertex)){
                    distanceFrom.put(vertex, totalDistance);
                    prevVertex.put(vertex, closestUnvisited);
                }
            }  
        } // End of while loop. Basically this loop is in charge of finding the shortest path.
          // the code below this determines wether it is found or not.
        
        if (!distanceFrom.containsKey(to)) {
            System.out.println(distanceFrom + " failed");
            return path;
        }

        String v = to;
        while (v != null) {
            path.addFirst(v);
            
            if(prevVertex.containsKey(v)){
                v = prevVertex.get(v);
            }
        }
        
        System.out.println("Travel time: " + distanceFrom.get(to) + " minutes");
        return path;
    }
}

    // Use a HashMap<String, TerminalLocation> for finding locations by name.
    // For each name keep a list of outgoing edges. An Edge can be a small class
    // inside this one with the neighbour's name and the travel time in minutes.

    // boolean contains(String name)
    //     Trim the name and check the map. Return false for null or blank input.

    // void addLocation(String name)
    //     Create the TerminalLocation and an empty list of edges. If the name
    //     already exists, report it and leave all its routes alone.

    // void addRoute(String a, String b, int minutes)
    //     Check both places exist and minutes is positive before adding an edge.
    //     For a two-way route add a -> b and b -> a with the same time.
    //     If the route already exists, update its time instead of duplicating it.

    // String describe()
    //     Show every location, including ones without routes. For example
    //     Hall -> Security (2 min), Gate A (9 min)

    // String shortestPath(String start, String end)
    //     Use Dijkstra's algorithm because each route can take a different time.
    //     1. Check both names. Set the start distance to 0 and the rest to infinity.
    //     2. Pick the unvisited location with the smallest finite distance.
    //        If there isn't one, the remaining locations are unreachable.
    //     3. For each neighbour, add the edge time to the current distance.
    //        If this is faster, save the new distance and who we came from.
    //     4. Mark the current location visited. Repeat until end is picked.
    //     5. Follow the saved names backwards from end and reverse the path.
    //        Return the path and total minutes. Use null for no route so that
    //        AirportSystem knows to leave those bags in the queue.

    // Try Hall -> Gate A (9), Hall -> Security (2), Security -> Gate A (3).
    // The answer should be Hall -> Security -> Gate A (5 min).
    // Going from Hall to itself takes 0 minutes.