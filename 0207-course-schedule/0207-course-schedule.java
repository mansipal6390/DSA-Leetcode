class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> list = new ArrayList<>();
        int [] Indegree = new int[numCourses];

        for(int i = 0; i<numCourses; i++){
            list.add(new ArrayList<>());
        }
        for(int arr[]:prerequisites){
            int u = arr[0];
            int v = arr[1];


            list.get(u).add(v);
            Indegree[v]++;
        }
        int count = 0;
        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i<Indegree.length; i++){
            if(Indegree[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int rv = q.poll();

            count++;
            for(int nbr:list.get(rv)){
                Indegree[nbr]--;
                if(Indegree[nbr]==0)
                q.add(nbr);
            }
        }
        return count==numCourses;
        
    }
}