public class day097 {
   public static int faktor(int a){ 
    if (a<=1){
        return 1;
    }
    return a * faktor(a-1);
   }
    public static void main(String[] args) {
        System.out.println(faktor(0));
    }
}
