class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();

        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }

        for(int []pair : prerequisites){
            int course =pair[0];
            int prereq = pair[1];
            adj.get(prereq).add(course);
        }

        int[] state = new int[numCourses];

        for(int i=0;i<numCourses;i++){
            if(state[i] == 0){
                if(hasCycle(i,adj,state)){
                    return false;
                }
            }
        }
        return true;
    }

    private boolean hasCycle(int node,List<List<Integer>> adj,int[] state){
        state[node] = 1;

        for(int neighbour : adj.get(node)){
            if(state[neighbour]== 1){
                return true;
            }

            if(state[neighbour]  == 0 ){
                if(hasCycle(neighbour,adj,state)){
                    return true;
                }
            }
        }

        state[node] = 2;
        return false;
    }
}
