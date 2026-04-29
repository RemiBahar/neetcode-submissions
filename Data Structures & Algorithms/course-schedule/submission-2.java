class Solution {
    // global variables
    int coursesTaken;
    boolean stopExecuting;
    boolean[] taken;


    public boolean canFinish(int numCourses, int[][] prerequisites) {
        // Reset global variables
        coursesTaken = 0;
        stopExecuting = false;
        taken = new boolean[numCourses];

        // Build graph
        Map<Integer, List<Integer>> adjacencyList = new HashMap<>();
        
        for(int course = 0; course < numCourses; course++){
            adjacencyList.put(course, new LinkedList<>());
        }

        // Add edges
        for(int index = 0; index < prerequisites.length; index++){
            int course = prerequisites[index][0];
            int prerequisite = prerequisites[index][1];

            adjacencyList.get(course).add(prerequisite);
        }

        // Call DFS on each node        
        for(int course = 0; course < numCourses; course++){
            if(stopExecuting){
                return false;
            }
            
            dfs(course, adjacencyList, new boolean[numCourses], numCourses);
        }

        return coursesTaken == numCourses && !stopExecuting;
    }

    public void dfs(int course, Map<Integer, List<Integer>> adjacencyList, boolean[] visited, int numCourses){
        // Base case 0 - stop executing
        if(stopExecuting){
            return;
        }

        // Base case 1 - exceeded number of courses
        if(coursesTaken > numCourses){
            stopExecuting = true;
            return;
        }

        // Base case 2 - already taken
        if(taken[course]){
            return;
        }

        // Base case 3 - cycle detected
        if(visited[course]){
            stopExecuting = true;
            return;
        }

        // Mark current course as visited
        visited[course] = true;

        // DFS on pre-requisites
        for(int prerequisite : adjacencyList.get(course)){
            dfs(prerequisite, adjacencyList, visited, numCourses);
        }

        // Mark courses as taken
        taken[course] = true;
        coursesTaken++;
    }
}
