class Solution {
    public boolean canAliceWin(int n) {
        int r = 10;
        boolean at = true;
        while (n >= r) {
            n -= r;
            r--;
            at = !at;
        }
        return !at;
    }
}