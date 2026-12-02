class Solution {
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {

        int n = s.length();

        ArrayList<Integer>[] graph = new ArrayList[n];

        for(int i=0;i<n;i++){
            graph[i] = new ArrayList<>();
        }

        for(List<Integer> pair : pairs){
            int u = pair.get(0);
            int v = pair.get(1);

            graph[u].add(v);
            graph[v].add(u);
        }

        boolean[] visited = new boolean[n];

        char[] arr = s.toCharArray();

        for(int i=0;i<n;i++){

            if(!visited[i]){

                ArrayList<Integer> indexes = new ArrayList<>();
                ArrayList<Character> chars = new ArrayList<>();

                dfs(i, graph, visited, indexes, chars, arr);

                Collections.sort(indexes);
                Collections.sort(chars);

                for(int j=0;j<indexes.size();j++){
                    arr[indexes.get(j)] = chars.get(j);
                }
            }
        }

        return new String(arr);
    }

    public void dfs(int node, ArrayList<Integer>[] graph,
                    boolean[] visited,
                    ArrayList<Integer> indexes,
                    ArrayList<Character> chars,
                    char[] arr){

        visited[node] = true;

        indexes.add(node);
        chars.add(arr[node]);

        for(int next : graph[node]){
            if(!visited[next]){
                dfs(next, graph, visited, indexes, chars, arr);
            }
        }
    }
}