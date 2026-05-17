/*
//FOR READ THE FILE AND DISPLAY THE CONTAINS OF FILE 
import java.io.*;
import java.util.*;
class Files{
    public static void main(String args []){
        Scanner r=new Scanner(System.in);
        System.out.println("ENTER THE FILE NAME ");
        String fname=r.nextLine();

        try{
            FileInputStream fin=new FileInputStream(fname);
            int x=fin.read();
            
            while(x!=-1){
                System.out.print((char)x);
                x=fin.read();
                
            }
            fin.close();
        }
        catch(FileNotFoundException e){
            System.out.println("FILE DOES NOT EXISTS");
        }
        catch(IOException e){
            System.out.println(e);
        }
    }
}*/

/*
//COPY THE CONTAINS OF FILE
import java.io.*;
import java.util.*;
class Files{
    public static void main(String args []){
        Scanner r=new Scanner(System.in);
        System.out.println("ENTER THE S FILE NAME ");
        String fname=r.nextLine();

        try{
            FileInputStream fin=new FileInputStream(fname);

            System.out.println("ENTER THE D FILE NAME ");
            String dname=r.nextLine();

            FileOutputStream fout=new FileOutputStream(dname);

            int x=fin.read();
            while(x!=-1){
                fout.write((byte)x);
                x=fin.read();
            }
            System.out.println("COPIED BRO");
            fin.close();
            fout.close();
        }
        catch(FileNotFoundException e){
            System.out.println("FILE DOES NOT EXISTS");
        }
        catch(IOException e){
            System.out.println(e);
        }
    }
}
*/

/*
//OBJECT STREAM
import java.io.*;
import java.util.*;
class Files implements Serializable{
    public static void main(String args[]) throws IOException{
        Vector<Integer> a=new Vector<Integer>();
        a.add(10);
        a.add(20);
    

    ObjectOutputStream b=new ObjectOutputStream(new FileOutputStream("A.java"));
    b.writeObject(a);
    b.close();
    
    }
}
*/

/*
//read text file line by line 
import java.io.*;
import java.util.*;
class Files{
    public static void main(String args []){
        Scanner r=new Scanner(System.in);
        System.out.println("ENTER THE FILE NAME ");
        String fname=r.nextLine();
        try{
            BufferedReader fin=new BufferedReader(new FileReader(fname));
            String line=fin.readLine();
            int c=1;
            while(line!=null){
                System.out.println(c+"\t"+line);
                line=fin.readLine();
                c++;
            }
            fin.close();
    
        }
        catch(FileNotFoundException e){
            System.out.println("FILE NOT FOUND ");
        }
        catch(IOException e){
            System.out.println(e);
        }
    }
}
*/

/*
//write data into the file 
import java.io.*;
import java.util.*;
class Files{
    public static void main(String args[])throws FileNotFoundException{
        Scanner a=new Scanner(System.in);
        System.out.println("ENTER THE FILE NAME ");
        String fname=a.nextLine();

        int y=003;
        String x="REHAN ";
        PrintWriter fout=new PrintWriter(fname);
        fout.println(y);
        fout.println(x);
        fout.println("REHAN SHIAKH BROKEN");
        fout.close();
    }
}*/
/*
//methods of file class 
import java.io.*;
import java.util.*;
class Files{
    public static void main(String args[]){
        Scanner r=new Scanner(System.in);
        System.out.println("ENTER THE FILE NAME ");
        String fname=r.nextLine();

        File a=new File(fname);
        System.out.println(a.exists());
        System.out.println(a.length());
        System.out.println(a.getName());
    }
}*/

/*
//COUNT WORDS FROM FILES 
import java.io.*;
import java.util.*;
class Files{
    public static void main(String args [])throws IOException{
            Scanner r=new Scanner(System.in);
            System.out.println("ENTER THE FILE NAME ");
            String fname=r.nextLine();
            int w=0;

            FileReader fin=new FileReader(fname);
            int x=fin.read();

            while(x!=-1){
                if(x==(byte)' ')
                w++;

                x=fin.read();
            } 
            fin.close();
            System.out.println("WORDS IS :- "+w);
            
    }
}*/