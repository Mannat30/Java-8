public class Code3 {
    public static void main(String[]args){
    calculator cc=(a,b)->a+b;
    calculator sub=(a,b)->a-b;
    calculator mul=(a,b)->a*b;
    calculator div=(a,b)->a/b;
 System.out.println(cc.find(3,4));
 System.out.println(sub.find(5,3));
    }
    
}
interface calculator{
    int find(int a,int b);
}
