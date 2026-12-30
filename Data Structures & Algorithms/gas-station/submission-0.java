class Solution {
    public int canCompleteCircuit(int[] gas, int[] cost) {
        int tank = 0;
        int start = 0;
        int total = 0;
        for(int i = 0; i < gas.length; i++)
        {
            tank += gas[i];
            if(cost[i] > tank)
            {
                start = i + 1;
                tank = 0;
            }
            else
                tank -= cost[i];
            
            int net = gas[i] - cost[i];
            total += net;
        }
       
        if(total < 0)
            return -1;
        return start;
    }
}
