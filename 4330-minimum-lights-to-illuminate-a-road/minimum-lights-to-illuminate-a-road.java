class Solution {
    public int minLights(int[] lights) {
        int n= lights.length;

        int[]result= new int[n+1];

        int count=0;
        int ans=0;
        for(int i=0;i<n;i++){
            int v= lights[i];

            if(v>0){
                int left= Math.max(0,i-v);
                int right= Math.min(n-1,i+v);

                result[left]++;
                result[right+1]--;
            }
        }

        for(int i=0;i<n;i++){
            count+= result[i];

            if(count==0){
                ans++;
                count=1;
                result[Math.min(i+3,n)]--;
            }
        }

        return ans;
    }
}