class Solution {
    public int maxLevel(int x, int fastRate, int slowRate, int t) {
        
        if (x < 70) {
            int levelsTo70 = 70 - x;
            int maxFastLevels = t / fastRate;
            
           
            if (maxFastLevels < levelsTo70) {
                return x + maxFastLevels;
            }
            
            // Reach level 70 and deduct the elapsed time
            t -= levelsTo70 * fastRate;
            x = 70;
        }
        
        
        int maxSlowLevels = t / slowRate;
        return Math.min(100, x + maxSlowLevels);
    }
}