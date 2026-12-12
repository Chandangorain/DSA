package String;
import java.util.*;
public class Shift {
    public static String shiftString(String s,int[][]shift){
        for(int i=0;i<shift.length;i++){
            int direction=shift[i][0];
            int amount=shift[i][1];
            
            for(int j=0;j<amount;j++){
                if(direction==0){       // left shift substring(1)= yz ; s.charAt(0)= x ; s= yz+x= yzx
                    s=s.substring(1)+s.charAt(0);

                }else{          // right shift s.charAt(2)= z ; substring(0,2)= xy ;   s= z+xy= zxy . substring(0,2) means element from 0 to 2 but not including 2
                    s=s.charAt(s.length()-1)+s.substring(0,s.length()-1);
                }
            }
        }
        return s;

    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int n=sc.nextInt();
        int[][]shift=new int[n][2];
        for(int i=0;i<n;i++){
            shift[i][0]=sc.nextInt();
            shift[i][1]=sc.nextInt();
        }
        System.out.println(shiftString(s,shift));
    }
    
}
