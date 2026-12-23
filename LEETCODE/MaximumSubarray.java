class Solution53{
    public int MaximumSubarray1(int[] arr){
        int maxSum=0;
        for(int i=0;i<arr.length;i++){
        int currentSum=0;
             for(int j=i;j<=arr.length;j++){
                currentSum+=arr[j];
                maxSum=Math.max(maxSum,currentSum);
             }
        }
        return maxSum;
    }

// kadanes algo
    public int MaxSubarray(int[] arr){
         int maxSum=0;
         int currentSum=0;
         for(int i=0;i<arr.length;i++){
            currentSum+=arr[i];
            maxSum=Math.max(maxSum, currentSum);
            if(currentSum<0){
                currentSum=0;
            }
         }
         return maxSum;
    }

    public static void main(String[] args){
        // System.out.println("hello");
    }
}