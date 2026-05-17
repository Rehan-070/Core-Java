import java.util.*;
class VRS{
    
    public static void main(String [] args){
        Scanner a=new Scanner(System.in);
        System.out.print("\n ENTER THE SIZE OF VECTOR : ");
        int x=a.nextInt();
        Vector<Integer> v=new Vector<Integer>(x);               
        System.out.print("\n========================================");
        System.out.println("\n");

        int b,ch;
        do{

        System.out.println("1 . ADD ELEMENT  ");
        System.out.println("2 . CHEACK VECTOR ");
        System.out.println("3 . CHEACK VECTOR SIZE ");
        System.out.println("4 . CHEACK ELEMENT CONTAINS OR NOT  ");
        System.out.println("5 . CHEACK EMPTY OR NOT ");
        System.out.println("6 . REPLACE THE ELEMENT FROM SPECIFIED INDEX ");
        System.out.println("7 . CHEACK VECTOR CAPACITY");
        System.out.println("8 . REMOVE ELEMENT FROM VECTOR ");
        System.out.println("9 . EXIT ");
        System.out.println("PLEASE SELECT YOUR CHOICE [1 TO 9] ");
        System.out.println("\n");
        System.out.println("\n========================================");
        System.out.println("MAKE YOUR CHOICE ");
        ch=a.nextInt();
        System.out.print("\n========================================");
        System.out.println("========================================");  

        switch(ch){
            case 1:
                System.out.print(" \nENTER THE ELEMENT FOR ADD INTO THE VECTOR : ");
                b=a.nextInt();
                v.add(b);
                System.out.print("\n========================================");
                System.out.println("\n");

                break;

            case 2:
            
                System.out.print(" \nVECTOR IS : "+v);
                System.out.print("\n========================================");
                System.out.println("\n");

                break;
            case 3:
            
                System.out.print(" \nVECTOR SIZE IS : "+v.size());
                System.out.print("\n========================================");
                System.out.println("\n");

                break;


            case 4:
                System.out.print("\n ENTER THE ELEMENT FOR CHEACK VECTOR CONTAINS THIS ELEMENT OR NOT : ");
                b=a.nextInt();
                if(v.contains(b)){
                    System.out.print("\n ELEMENT "+b+" IS PRECENT IN VECTOR ");
                }
                else{
                    System.out.print("\n ELEMENT "+b+" IS NOT PRECENT IN VECTOR ");
                }
                System.out.print("\n========================================");
                System.out.println("\n");
                break;

            case 5:

                if(v.isEmpty()){
                    System.out.print("\n VECTOR IS EMPTY ");
                }
                else{
                    System.out.print("\n VECTOR IS NOT EMPTY");
                }
                System.out.print("\n========================================");
                System.out.println("\n");
                break;

            case 6:
                System.out.print("\n ENTER THE INDEX NUMBER : ");
               int u=a.nextInt();
                System.out.print("\n ENTER THE NEW ELEMENT  : ");
                int h=a.nextInt();
                System.out.print(v.set(u,h)+" IS REMOVE FROM VECTOR AND REPLACE WITH \n"+h);
                System.out.print("\n========================================");
                System.out.println("\n");
                break;
            case 7:
            
                System.out.print("\n VECTOR CAPACITY IS : "+v.capacity());
                System.out.print("\n========================================");
                System.out.println("\n");

                break;
            case 8:
                System.out.print("\n ENTER THE INDEX FOR  REMOVE ELEMENT FROM VECTOR : ");
                b=a.nextInt();
                System.out.print(v.remove(b)+" IS REMOVE FROM VECTOR \n");
                System.out.print("\n========================================");
                System.out.println("\n");
                break;


            case 9:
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