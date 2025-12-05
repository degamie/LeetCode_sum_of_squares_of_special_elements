class Solution {
  //New Approach
    public int sumOfSquares(int[] nums) {
      //T(C(N))==O(N)and S(C(N))==O(1) as it requires const space alloc iteratively 
        int sq;int sum=0; int j=1;   //Var's Declare and 
        for(int i=0;i<nums.length;i++){//nums's Length iteration
              if(nums.length%j==0){//Checking Nums's indx's Divisibility
                  sq=nums[i]*nums[i];//square Val    Declare
                  sum=sum+sq;//Calc nums's Squares Val
              }
              j++;//Incr jth Indx
        }
    return sum;//Printing Sum
    }
}
//Old Approach
// class Solution {
//     public int sumOfSquares(int[] nums) {
//      int out=0;int n=nums.length;
//      for(int i=0;i<n;i++){
//         for(int j=i+1;i<n-1;j++){
//            if(nums[i]%n==0 && n%i==0){
//             out+=Math.max(nums[i]*nums[i]+nums[j]*nums[j+(n-1)+1]);
//            }
//      }}return out;   
// }
// }
