package collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class otp 
{
    public static void main(String[] args)
    {
        otp o=new otp();
        o.arraylist();
        
    }
    public void arraylist()
    {
        Scanner sc=new Scanner(System.in);
        ArrayList<Arraylistcon> a=new ArrayList();
        int count=0;

        while(true)
        {
        System.out.println("1.Entering \n2.Searching \n3.exit");
        System.out.print("Enter your choice  :");
        int ch=sc.nextInt();
            if(ch<4)
            {
            if(ch==1)
            {
                System.out.print("Enter your Name  :");
                String name=sc.next();
                System.out.print("Enter your age  :");
                int age=sc.nextInt();
                System.out.print("Enter your dressmodel  :");
                String dress=sc.next();
                System.out.print("Enter your size(S/M/XL/XXL/3XL)  :");
                String size=sc.next();
                System.out.print("Enter your expected price  :");
                int price=sc.nextInt();
                a.add(new Arraylistcon(name,age,dress,size,price));
                count++;
                System.out.println(count +" Details are inserted\n");
            }
            else if(ch==2)
            {
                System.out.print("Your OTP  ::");
                int otp=(int)(Math.random()*10000);  //ethama '0' iruko avolo digit otp tharum
                System.out.println(otp);
                System.out.print("Enter your OTP :");
                int otp1=sc.nextInt();
                System.out.println("");
                if(otp!=otp1)
                {
                    System.out.println("OTP is mismatch!!!....Enter Correctly");
                }
                else if(otp==otp1)
                {
                    System.out.println("**Searching your details**");
                    System.out.print("Please Enter your name  : ");
                    String name1=sc.next();
                    boolean b=false;
                    for(Arraylistcon obj:a)
                    {
                        if(obj.name.equalsIgnoreCase(name1))
                        {
                            b=true;
                            System.out.println("\n**Your Details is Found**");
                            obj.print();
                            System.out.println("");
                            break;
                        }
                    }
                    if(b==false)
                    {
                         System.out.println("**Your Details are not there**\n");
                    }
                }
               
            }
            else if(ch==3)
            {
                System.out.println("Thank you !!!");
                break;
            }
            }
            else
            {
                System.out.println("Enter only 1-3");
            }
                
        }
    }
    
}
