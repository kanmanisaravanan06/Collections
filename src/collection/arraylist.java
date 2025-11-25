package collection;

import java.util.ArrayList;
import java.util.Iterator;

public class arraylist {
    public static void main(String[] args) 
    {
        arraylist c=new arraylist();
        c.collect();
    }
    public void collect()
    {
        ArrayList<String> a=new ArrayList<>();
        a.add("KANMANI");
        a.add("SANTHIYA");
        a.add("JOO");
        a.add("SANKARI");
        a.add("PRIYA");
        System.out.println(a); //ela elements um print panum
        a.add(1,"CHETA");
        System.out.print("Add element in 1st pos  :");
        System.out.println(a); //1st pos la cheta varum
        System.out.println("2nd index element  :"+a.get(2)); //return pannum
        System.out.println("Update 5th position  :"+a.set(5,"DHARU"));  //update pannum
        System.out.println("After updation  :"+a);
        System.out.println("Remove 5th positon  :"+a.remove(5));  //remove("DHARU") kuda kudukalam
        System.out.println("After deletion  :"+a);
        System.out.println("ArrayList Size  :"+a.size());  //sixe return panum
        System.out.println("KANMANI-Contains  :"+a.contains("KANMANI"));  //array la iruntha true return panum
        System.out.println("Index for joo  :"+a.indexOf("JOO"));
        System.out.println("****ITERATOR USE PANNI ITERATE PANDROM****");
        Iterator<String> i=a.iterator();
       // System.out.println(i.hasNext());//return boolean next element iruntha true ilana false
        while(i.hasNext())
        {
            System.out.println(i.next());//next element irukura vara print pannum
        }
        System.out.println("LIST CLEAR PANITOM ");
        a.clear();
        if(a.isEmpty())
        {
            System.out.println("LIST IS EMPTY ");
        }
    }
    
}
