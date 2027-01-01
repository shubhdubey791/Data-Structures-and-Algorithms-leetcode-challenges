class Solution {
    static int fibb(int x){
if(x==0)
return 0;
if(x==1)
return 1;
else 
return fibb(x-1)+fibb(x-2);

        
    }
    public int fib(int n) {
      return fibb(n);  
    }
}