import java.util.*;
class MIC{
    static int  countDigit(String s)
    {
        int n = Integer.parseInt(s);
        int c=0;
        while(n!=0)
        {
            n=n/10;
            c++;
        }
        return c;
    }
    static int mul(int no,int index )
    {
        return no*index;
    }
    public static void main(String args []){
        Scanner a=new Scanner(System.in);
        int b,ch;
        do{

        System.out.println("1 . CHEAK HEXADECIMAL ");
        System.out.println("2 . CHEAK BINARY ");
        System.out.println("3 . CHEAK OCTAL ");
        System.out.println("4 . EXIT ");
        System.out.println("PLEASE SELECT YOUR CHOICE [1 TO 4] ");
        System.out.println("\n");
        System.out.println("\n========================================");
        System.out.println("MAKE YOUR CHOICE ");
        ch=a.nextInt();
        System.out.print("\n========================================");
        System.out.println("========================================");  

        switch(ch){
            case 1:
                System.out.println(" ENTER THE NUMBER FOR CHECKING HEXADECIMAL : ");
                b=a.nextInt();
                System.out.print("\nHEXADECIMAL OF "+b+" IS :- "+Integer.toHexString(b));
                System.out.print("\n========================================");
                System.out.println("\n");

                break;

            case 2:
                byte bits =4;   
                System.out.println("ENTER THE NUMBER FOR CHECKING BINARY :- ");
                b = a.nextInt();
                String s = Integer.toBinaryString(b);   
                int no = MIC.countDigit(s);
                int i=0;
                while(no>MIC.mul(i,bits))
                {
                    i++;
                }
                no=(bits*i)-no;
                System.out.print("BINARY IS : ");
                for(i=0;i<no;i++)              
                System.out.print("0");
                System.out.print(s);
                System.out.print("\n========================================");
                System.out.println("\n");
                break;

            case 3:
                System.out.println(" ENTER THE NUMBER FOR CHECKING OCTAL : ");
                b=a.nextInt();
                System.out.print("\nOCTAL OF "+b+" IS :- "+Integer.toOctalString(b));
                System.out.print("\n========================================");
                System.out.println("\n");
                break;

            case 4:
                System.out.println("VISIT AGAIN");
                System.out.println("========================================");
                System.exit(0);
              //  System.out.println("VISIT AGAIN");
            default:
                System.out.println("INVALID CHOICE PLEASE TRY AGAIN !!!");
                System.out.println("========================================");
        }
    }while(true);
  } 
}
