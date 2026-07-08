public class code4 {
   public static void main(String[]args){
    Gee g=(name)->"hello"+name;
    System.out.print(g.pp("Mannat"));
   }
    

}
interface Gee{
    String pp(String name);
}
