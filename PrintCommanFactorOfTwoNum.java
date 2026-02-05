// Comman factor of two num
// Example: 12=1,2,3,4,6,12
        // 6=1,2,3,6     Comman factor=1,2,3,6

public class PrintCommanFactorOfTwoNum {
    public static int commanFactor(int num1,int num2){
        int n1=num1;
        int n2=num2;
        int i=1;
        int count=0;
        if(n1>n2){
            while(i<=n1){
                if(n1%i==0 && n2%i==0){
                    count++;
                }
                i++;
            }
            return count;
        }
        else{
            while(i<=n2){
                if(n1%i==0 && n2%i==0){
                    count++;
                }
                i++;
            }
            return count;
        }
        
    }
    public static void main(String[] args) {
        int num1=30;
        int num2=25;
        int result=commanFactor(num1, num2);
        System.out.println("Count of comman factors is : "+result);
        
    }
}
