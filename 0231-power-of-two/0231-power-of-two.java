class Solution {
    public boolean isPowerOfTwo(int n) {
    //    if(n < 0) return false;
    //     else if(n == 1) return true;
    //     else{
    //         while(n%2 == 0){
    //             n=n/2;
    //         }
    //          return n==1;
    //     }
      
       if(n==1) return true;
        if(n <= 0 || n%2 != 0) return false;
       return isPowerOfTwo(n/2);
    }
}