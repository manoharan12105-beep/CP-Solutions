class Solution {
    public int kokoEat(int[] piles, int h) {
        int right = 0, left = 1;
        for(int pile : piles) {
            right = Math.max(right, pile);
        }
    
        int mid = 0;
        while(left <= right) {
            mid = (left + right) / 2;
            if(canEat(mid, piles, h)) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
    
        return left;
    }
    
    private boolean canEat(int banana, int[] piles, int h) {
        long taken = 0;
    
        for(int pile : piles) {
            taken += pile / banana;
            if(pile % banana != 0) {
                taken++;
            }
    
            if(taken > h)
                return false;
        }
    
        return taken <= h;
    }
}
