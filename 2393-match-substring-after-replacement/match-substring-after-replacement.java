
class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] map = new boolean[128][128];

        
        for(int i=0; i<mappings.length; i++){
            char old = mappings[i][0];
            char ne = mappings[i][1];

            map[old][ne] = true;
        }

        // Check every possible substring
        for(int i=0; i<=s.length()-sub.length(); i++){

            boolean valid = true;

            for(int j=0; j<sub.length(); j++){

                char a = sub.charAt(j);
                char b = s.charAt(i+j);

                if(a != b && !map[a][b]){
                    valid = false;
                    break;
                }
            }

            if(valid){
                return true;
            }
        }

        return false;
    }
}
