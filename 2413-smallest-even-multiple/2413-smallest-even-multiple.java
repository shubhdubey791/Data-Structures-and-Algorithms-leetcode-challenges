class Solution {
     static int gcd(int a , int b){
    
        while(b!=0){
           int rem = a%b;
           a= b;
           b=rem;
            
        }
        return a;
    }
    static int lcm(int x,int y){
        return (x*y)/gcd(x,y);
    }
    public int smallestEvenMultiple(int n) {
       return lcm(2,n);
    }
}