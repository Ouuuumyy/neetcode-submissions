class Solution {
    public int[] plusOne(int[] digits) {
        int sum = 0;
        int carry = 1;
        for(int i = digits.length - 1; i >= 0; i--)
        {
            sum = digits[i] + carry;  
            digits[i] = sum % 10;
            carry = sum /10;
            if(carry == 0)
                break;
        }

        if(carry> 0)
        {
            int[] res = new int[digits.length + 1];
            res[0] = carry;
            for(int i = 0; i < digits.length; i++)
                res[i + 1] = digits[i];
            return res;
        }
        
        return digits;
        
        
       
    }
}
