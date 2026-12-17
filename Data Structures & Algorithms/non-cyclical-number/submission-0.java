class Solution {
    public boolean isHappy(int n) {
        int sum = 0;
        Set<Integer> set = new HashSet<>();
        while(n != 1)
        {
            sum = 0;
            while(n >= 1)
            {
                int i = n % 10;
                sum += i * i;
                n /= 10;
            }
            if(set.contains(sum))
                return false;
            set.add(sum);
            n = sum;
        }
        return true;
    }
}
