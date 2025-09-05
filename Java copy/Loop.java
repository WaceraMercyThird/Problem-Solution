public class Loop{

    public static void main(String[] arg) {
        int[] number = {45, 89, 90};
           for ( int i=0; i<number.length; i++){
               System.out.println(number[i]);
            }
           //0(n2)
           for ( int num : number){
               System.out.println(num);
        }
       }
   
}
