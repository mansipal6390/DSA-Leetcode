
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {

        List<List<Integer>> list = new ArrayList<>();
        int[] indegree = new int[numCourses];

        for(int i = 0; i < numCourses; i++) {
            list.add(new ArrayList<>());
        }

    
        for(int[] arr : prerequisites) {
            int u = arr[0];
            int v = arr[1];

            list.get(v).add(u);
            indegree[u]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < numCourses; i++) {
            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        int[] ans = new int[numCourses];
        int index = 0;

        while(!q.isEmpty()) {

            int rv = q.poll();

            ans[index++] = rv;

            for(int nbr : list.get(rv)) {

                indegree[nbr]--;

                if(indegree[nbr] == 0) {
                    q.add(nbr);
                }
            }
        }

        if(index != numCourses) {
            return new int[0];
        }

        return ans;
    }
}
