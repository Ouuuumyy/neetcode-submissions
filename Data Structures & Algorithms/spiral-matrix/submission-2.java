class Solution {
    public List<Integer> spiralOrder(int[][] matrix) {
        List<Integer> list = new ArrayList<>();

        int left = 0;
        int right = matrix[0].length - 1;
        int top = 0;
        int buttom = matrix.length - 1;

        while(top <= buttom && left <= right)
        {
            for(int i = left; i <= right; i++)
                list.add(matrix[top][i]);
            top++;
            for(int j = top; j <= buttom; j++)
                list.add(matrix[j][right]);
            right--;
            if(buttom >= top)
            {

                for(int i = right; i >= left; i--)
                    list.add(matrix[buttom][i]);
                buttom--;
            }
            if(right >= left){

                for(int j = buttom; j >= top; j--)
                    list.add(matrix[j][left]);
                left++;
            }
            
        }
        return list;
    }
}
