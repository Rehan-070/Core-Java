import java.util.*;
class AA{
    
        static int countDigit(String s){
            int n=Integer.parseInt(s);
            int c=0;
            while(n!=0){
                n=n/10;
                c++;
            }
            return c;
        }
        static int mul(int no,int index){
            return no*index;
        }
        
        public static void main(String args[]){
         Scanner a=new Scanner(System.in);
                         byte bits=1;   
                System.out.println("ENTER THE NUMBER :- ");
               String b = a.nextLine();
                   
                int no = AA.countDigit(b);
                int i=-1;
                while(no>AA.mul(i,bits))
                {
                    i++;
                }
                no=(bits*i)-no;
                System.out.print(" NUMBER IS : ");
                for(i=0;i<no;i++)              
                System.out.print("0");
                System.out.print(b);
        
        }
}