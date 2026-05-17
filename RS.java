/*
//PTD CLASSES AND OBJECT
import java.util.*;
class RS{
    int b;
    String a;
    void getDeta(){
        Scanner r=new Scanner(System.in); 
        System.out.print("\n ENTER NAME :- ");
         a=r.nextLine();
        System.out.print("\n ENTER THE ID :- ");
         b=r.nextInt();
    }
    void putData(){
        System.out.print("\nTHE NAME IS :- "+a);
        System.out.print("\nTHE ID IS :- "+b);
    }
    public static void main(String args[]){
       RS r1=new RS();
       RS r2=new RS();

       System.out.println("\n1ST EMP : ");
       r1.getDeta();
       r1.putData();
       System.out.println("\n========================="); 
       System.out.println("\n2ND EMP : ");
       r2.getDeta();
       r2.putData();
       
       System.out.println("\n========================="); 

    }
}*/

/*
//ARRAY OF OBJECT
import java.util.*;
class RS{
    int b;
    String a;
    void getData(){
        Scanner r=new Scanner(System.in); 
        System.out.print("\n ENTER NAME :- ");
         a=r.nextLine();
        System.out.print("\n ENTER THE ID :- ");
         b=r.nextInt();
    }
    void putData(){
        System.out.print("\nTHE NAME IS :- "+a);
        System.out.print("\nTHE ID IS :- "+b);
    }
    public static void main(String args[]){
        RS [] e=new RS[5];


        for(int i=0;i<e.length;i++){
            e[i]=new RS();
            e[i].getData();
        }       
        for(RS t: e){
            t.putData();
        }
    }
}
*/

/*
//FOR TOW TYPES OF COSTRUCTORS
class RS{
    int x;
    String y;
    RS(){
    }
    RS(int a,String b){
        x=a;
        y=b;
    }
    void display(){
        System.out.println("THE ID IS :- "+x);
        System.out.println("THE NAME IS :- "+y);
    }
    public static void main(String args[]){
        RS r=new RS();
        RS p=new RS(10,"REHAN SHAIKH");
        r.display();
        p.display();
    }
}*/


//FOR STATIC FIELDS
class RS{
    int x;
    static String y;
    RS(){
    }
    RS(int a,String b){
        x=a;
        y=b;
    }
    void display1(){
        System.out.println("THE NAME IS :- "+x);
    }
    void display2(){
        System.out.println("THE NAME IS :- "+y);
    }
    public static void main(String args[]){
        RS r=new RS();
        RS p=new RS(10,"REHAN SHAIKH");
        r.display1();
        r.display2();
        p.display1();
        p.display2();
    }
}


/*
//PACKAGE DICLARETION BY USING FULL CALLIFED NAME 
class RS{
    public static void main(String args []){
        java.util.Date r=new java.util.Date();
        System.out.println(r);
    }
}
*/

/*
//COPY FILE INTO ANOTHER
import java.io.*;
import java.util.*;
class RS{
    public static void main(String args[]){
    Scanner r=new Scanner(System.in);
    System.out.println("ENTER THE DEST FILE NAME :- ");
    String in=r.nextLine();
    try{
        FileInputStream a=new FileInputStream(in);

        System.out.println("ENTER THE SOURCE FILE NAME :- ");
        String out=r.nextLine();

        FileOutputStream b=new FileOutputStream(out);

        int c=a.read();
        while(c!=-1){
            b.write((byte)c);
            c=a.read();
        }
        a.close();
        b.close();
        System.out.println("COPIED ");
    }    
    catch(FileNotFoundException e){
        System.out.println("FILE DOES NOT EXIST");
    }
    catch(IOException e){
        System.out.println(e);
    }
    }
}*/

/*
//MULTI THREADING PROGRAM
class A extends Thread{
     public void run(){
        for(int i=0;i<10;i++){
            System.out.println("REHAN ");
        }
        System.out.println("END OF THREAD A");
     } 
}
class B extends Thread{
    public void run(){
        for(int j=0;j<10;j++){
            System.out.println("AKILODDIN ");
        }
        System.out.println("END OF THREAD B");
    }
} 
class C extends Thread{
    public void run(){
        for(int i=0;i<10;i++){
            System.out.println("SHAIKH ");
        }
        System.out.println("END OF RHREAD C");
    }
    
}
class RS{
    public static void main(String args[]){
        A a=new A();
        B b=new B();
        C c=new C();

        a.start();
        b.start();
        c.start();
    }
}*/
/*
//FOR THREAD IN INFINYTY
class A extends Thread{
    public void run(){
        for(;;){
            System.out.println("REHAN 11111");
        }
    }
}
class B extends Thread{
    public void run(){
        for(;;){
        System.out.println("REHAN 22222");
       }
    }
}
class C extends Thread{
    public void run(){
        for(;;){
            System.out.println("REHAN 33333");
        }
    }
}
class RS{
    public static void main(String args []){
        A a=new A();
        B b=new B();
        C c=new C();

        a.start();
        b.start();
        c.start();
    }
}*/

/*import java.util.*;
class RS{
    public static void main(String args []){
        Vector<Integer> a=new Vector<Integer>();
        a.add(10);
        a.add(20);
        a.add(40);
        System.out.println(a);

        a.add(2,30);//FOR INSERT ON THE SPECIFIED INDEX
        System.out.println(a);

        System.out.println("CAPACITY IS : "+a.capacity());//FOR CHEACK THE CAPACITY OF THE VECTOR 

        System.out.println("SIZE IS : "+a.size());

        System.out.println("CONTAINS : "+a.contains(90));

        System.out.println("INDEX IS : "+a.indexOf(39));

        System.out.println("REMOVE : "+a.remove(0));

        System.out.println("REMOVE THE SPECIFED ELEMENT FROM VECTOR : "+a.remove(1));

        System.out.println("EMPTY OR NOT : "+a.isEmpty());

        System.out.println(a);

        System.out.println("REPALCE : "+a.set(1,20));


    }
}*/

/*
//USING THIS KEYWORD ACCESS PARAMETRS  
class RS{
    int x;
        RS(int x){
            this.x=x;
        }
        
    public static void main(String args[]){
        RS a=new RS(10);
        System.out.println("VALUE OF X IS = "+a.x);
    }
}*/
/*
//USING THIS KEYWORD ACCESS SETTER AND GETTER METHODS 
class RS{
    int a;

    //GET METHOD 
    void getData(int a){
        this.a=a;
    }

    //SET METHOD 
    int setData(){
        return this.a;
    }

    public static void main(String args []){
        RS c=new RS();
        c.getData(10);
        System.out.println("VALUE IS = "+c.setData());
    }
}*/

/*
//interface qustion
interface Salary{
     double basic_salary=10000.0;
     void Basic_Salary();
}
class Employee{
    String name;
    int age;
    Employee(String a,int b){
        name=a;
        age=b;
    }
    void display(){
        System.out.println("NEME IS : "+name);
        System.out.println("AGE IS : "+age);
    }
}
class Gross_Salary extends Employee implements Salary{
    double TA,DA,HRA;
    Gross_Salary(String a,int b,double c,double d,double e){
        super(a,b);
        TA=c;
        DA=d;
        HRA=e;
    }
   public void Basic_Salary(){
        System.out.println("BASIC SALARY IS :- "+basic_salary);
    }
    void Total_Sal(){
        display();
        Basic_Salary();
        double total_Sal =TA+DA+HRA;
        System.out.println("TOTAL SALARY IS :- "+total_Sal);
    }

}
class RS{
    public static void main(String args []){
        Gross_Salary a=new Gross_Salary("REHAN",10,1000,2000,2000);
        a.Total_Sal();
    }
}*/

/*
class Circle{
    static final double PI=3.14;
    double redius;
    double area;
    Circle(double r){
        redius=r;
    }
    void calculate(){
        area=PI*(redius*redius);
    }
    void display(){
        System.out.println("AREA OF CIRCLE :- "+area);
    }

}
class RS{
    public static void main(String args[]){
    Circle a=new Circle(18.8);
    a.calculate();
    a.display();
}}*/
/*
import java.util.*;
class RS{
    public static void main(String args []){
        Vector<Integer> a=new Vector<Integer>(6);
        a.add(05);
        a.add(15);
        a.add(25);
        a.add(35);
        a.add(45);

        System.out.println(a);

        a.add(1,10);

        System.out.println(a);

        a.remove(0);

        System.out.println(a);

        a.remove(3);

        System.out.println(a);
    }
}*/
/*
class A extends Thread{
    public void run(){
        for(int i=1;i<=50;i++){
            if(i%2==0){
                System.out.println(i+" even ");
            }
        }
    }
}
class B extends Thread{
    public void run(){
        for(int j=0;j<=50;j++){
            if(j%2!=0){
                System.out.println(j+" odd ");
            }
        }
    }
}
class RS{
    public static void main(String args []){
        A a=new A();
        B b=new B();

        a.start();
        b.start();
    }
}*/

/*
//TRIANGLE 
import java.applet.*;
import java.awt.*;
public class RS extends Applet{
    public void paint(Graphics g){
        g.setColor(Color.red);
        int [] a={50,50,100};
        int [] b={150,200,150};
        g.fillPolygon(a,b,3);
        g.drawString("TRIANGLE",50,250);
    }
}*/

/*
class RS{
    public static void main(String args []){
        int a[] ={10,79,45,67,2};
        int temp;
        
        for(int i=0;i<a.length;i++){
            System.out.println(a[i]);
            for(int j=0;j<a.length-1;j++){
                if(a[j]>a[j+1]){
                    temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }
        }
        for(int t:a){
            System.out.print(t+" ");
        }
    }
}*/