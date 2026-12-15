class Solution {
    
    public int add(int n) {
        if (n==0) return 0;        
        return (n%10) + add(n/10);
    }    
    public int pro(int n) {
        if (n==0) return 1;        
        return (n%10) * pro(n/10);
    }
    
    public int subtractProductAndSum(int n) {
        return pro(n) - add(n);
    }
}