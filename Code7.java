public class Code7 {
    public static void main(String[]args){
   Palindrome pp=(n)->{
    int i=0;
    int j=n.length()-1;
    while(i<j){
    if(n.charAt(i)!=n.charAt(j)){
        return false;
    }
    i++;
    j--;
}
return true;
    
   };
   System.out.println(pp.pali("mannat"));
}
    
}
interface Palindrome{
    boolean pali(String n);
}
