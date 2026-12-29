public class Solution {
    public int minLights(int[] lights) {
        boolean[] val = new boolean[lights.length];
        int p = 0;

        for(int i=0;i<lights.length;i++) {
            if(lights[i]>0) {
                p = Math.max(p,lights[i]);
            }
            if(p<=i)
                val[i]=true;
        }

        for(int i=lights.length-1;i>=0;i--) {
            if(lights[i]>0) {
                p = Math.min(p,lights[i]);
            }
            if(p<=i)
                val[i]=true;
        }

        int cur=0;
        int ans=0;

        for(int i=0;i<lights.length;i++) {
            if(!val[i]) {
                cur++;
                if(cur%2==0)
                    ans++;
            }
            else {
                cur=0;
            }
        }
        return ans;
    }
}