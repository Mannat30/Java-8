public class Code8 {
public static void main(String[]args){
        student ss=(name,marks)->marks>45;
        System.out.println(ss.pass("mannat",72));
         
    
}
interface student{
  boolean pass(String name,int marks);
}
}
