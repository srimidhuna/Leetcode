
class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {

        int l = flowerbed.length;
        int i = 0;

        while(n != 0 && i < l) {

            if(flowerbed[i] == 0) {

                int left = (i == 0) ? 0 : flowerbed[i-1];
                int right = (i == l-1) ? 0 : flowerbed[i+1];

                if(left == 0 && right == 0) {
                    flowerbed[i] = 1;
                    n--;
                }
            }

            i++;
        }

        return n == 0;
    }
}
