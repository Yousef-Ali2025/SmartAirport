package smartairport.datastructure;

public class CustomGraph{
    
    private static class Vertex{
        String vertexName;
        Boolean visited;
        int distance;
        
        public Vertex(String vertexName){
            this.vertexName = vertexName;
            this.visited = false;
            this.distance = Integer.MAX_VALUE;
        }
    }
    
    private static class Edge{
        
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
    
    CustomHashMap<String, CustomLinkedList<Edge>> graph = new CustomHashMap<>();
    
    public boolean containsVertex(String vertexName){
        return graph.containsKey(vertexName);
    }
    
    public void addLocation(String vertexName){
        CustomLinkedList<Edge> edgeList = new CustomLinkedList<>();
        
        if(!containsVertex(vertexName)){
            graph.put(vertexName, edgeList);
        }
    }
    
    public void addRoute(String from, String to, int weight){
        if(containsVertex(from) && containsVertex(to)){
            Edge routeTo = new Edge(to, weight);
            Edge routeBack = new Edge(from, weight);
            
            if(!graph.get(from).contains(routeTo)){
                
                graph.get(from).addLast(routeTo);
                graph.get(to).addLast(routeBack);
            }
            else{
                // Replace the existing weight to this new one
            }
        }
    }
    
    @Override
    public String toString(){
        String text = "===== Graph Adjacency List =====\n";
        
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
    
//    public CustomLinkedList shortestPath(String from, String to){
//        CustomLinkedList<Edge> path = new CustomLinkedList<>();
//        
//        if(containsVertex(from) && containsVertex(to)){ // <-- if it has the vertex
//            if(graph.get(from) != null && graph.get(to) != null){ // <-- if the vertex has edges
//                
//                
//            }
//            else return null;
//        }
//        else return null;
//    }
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