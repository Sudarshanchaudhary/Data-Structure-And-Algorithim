
class Solution {
    HashMap<Integer, ArrayList<Integer>> map = new HashMap<>();
    ArrayList<Integer> ans = new ArrayList<>();

    public int[][] validArrangement(int[][] pairs) {

        HashMap<Integer, Integer> indegree = new HashMap<>();
        HashMap<Integer, Integer> outdegree = new HashMap<>();

        for (int[] p : pairs) {
            map.putIfAbsent(p[0], new ArrayList<>());
            map.get(p[0]).add(p[1]);

            outdegree.put(p[0], outdegree.getOrDefault(p[0], 0) + 1);
            indegree.put(p[1], indegree.getOrDefault(p[1], 0) + 1);
        }

        int start = pairs[0][0];

        for (int node : outdegree.keySet()) {
            if (outdegree.getOrDefault(node, 0) >
                indegree.getOrDefault(node, 0)) {
                start = node;
                break;
            }
        }

        dfs(start);

        int[][] result = new int[pairs.length][2];

        int index = 0;

        for (int i = ans.size() - 1; i > 0; i--) {
            result[index][0] = ans.get(i);
            result[index][1] = ans.get(i - 1);
            index++;
        }

        return result;
    }

    public void dfs(int node) {
        ArrayList<Integer> list = map.get(node);

        while (list != null && !list.isEmpty()) {
            int next = list.remove(list.size() - 1);
            dfs(next);
        }

        ans.add(node);
    }
}
