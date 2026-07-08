public class Code5 {
    int max=0;
    public static void main(String[]args){
        Cc cc=(m,n)->m>n?m:n;
            
        
    System.out.print(cc.find(5,6));
    }
    
}
interface Cc{
    int find(int n,int m);
}
