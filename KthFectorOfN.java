// K-th Factor of n 

public class KthFectorOfN {
    public static int kthFactor(int num,int k){
        int n=num;
        int count=0;
        int i=1;
        if(n<k){
            return -1;
        }
        while(i<=n){
            if(n%i==0){
                count++;
                if(count==k){
                    return i;
                }
            }
            i++;
        }
        return -1;
    }
    public static void main(String[] args) {
        int num=12;
        int k=3;
        int result=kthFactor(num,k);
        System.out.println(result);
    }
    
}
