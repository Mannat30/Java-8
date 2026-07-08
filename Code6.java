public class Code6 {
    public static void main(String[] args) {
        Prime pp=(n)->{
            if(n<=1){
                return false;
            }
            for(int i=2;i*i<=n;i++){
                if(n%i==0){
                    return false;
                }
            }
            return true;
        };
        System.out.println(pp.cc(5));
    }
    
}
interface Prime{
    boolean cc(int n);
}
