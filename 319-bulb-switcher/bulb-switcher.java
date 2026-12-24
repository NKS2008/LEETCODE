/*
class Solution {
    public int bulbSwitch(int n) {
        boolean [] b = new boolean[n+1];
        for(int i = 1; i <= n; i++){
            for(int j = i; j <= n; j+=i){
                b[j] =! b[j];
            }
        }
        int c = 0;
        for(int i = 0; i <= n;i++){
            if(b[i]) c++;
        }
        return c;
    }
}
*/
class Solution {
    public int bulbSwitch(int n) {
        return (int)Math.sqrt(n);
    }
}
