
class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {

        for(int i = 0; i < n; i++) {
            if(group[i] == -1) {
                group[i] = m++;
            }
        }

        List<List<Integer>> groupGraph = new ArrayList<>();
        List<List<Integer>> itemGraph = new ArrayList<>();
        List<List<Integer>> groups = new ArrayList<>();

        for(int i = 0; i < m; i++) {
            groupGraph.add(new ArrayList<>());
            groups.add(new ArrayList<>());
        }

        for(int i = 0; i < n; i++) {
            itemGraph.add(new ArrayList<>());
            groups.get(group[i]).add(i);
        }

        int[] groupIndegree = new int[m];
        int[] itemIndegree = new int[n];

        for(int i = 0; i < n; i++) {
            for(int prev : beforeItems.get(i)) {

                if(group[prev] == group[i]) {
                    itemGraph.get(prev).add(i);
                    itemIndegree[i]++;
                } else {
                    groupGraph.get(group[prev]).add(group[i]);
                    groupIndegree[group[i]]++;
                }
            }
        }

        List<Integer> groupOrder = topo(groupGraph, groupIndegree);

        if(groupOrder.size() != m) return new int[0];

        int[] ans = new int[n];
        int index = 0;

        for(int g : groupOrder) {

            Queue<Integer> q = new LinkedList<>();

            for(int item : groups.get(g)) {
                if(itemIndegree[item] == 0) {
                    q.offer(item);
                }
            }

            int count = 0;

            while(!q.isEmpty()) {
                int curr = q.poll();

                ans[index++] = curr;
                count++;

                for(int next : itemGraph.get(curr)) {
                    itemIndegree[next]--;

                    if(itemIndegree[next] == 0) {
                        q.offer(next);
                    }
                }
            }

            if(count != groups.get(g).size()) {
                return new int[0];
            }
        }

        return ans;
    }

    public List<Integer> topo(List<List<Integer>> graph, int[] indegree) {

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < indegree.length; i++) {
            if(indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> ans = new ArrayList<>();

        while(!q.isEmpty()) {
            int curr = q.poll();
            ans.add(curr);

            for(int next : graph.get(curr)) {
                indegree[next]--;

                if(indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return ans;
    }
}
