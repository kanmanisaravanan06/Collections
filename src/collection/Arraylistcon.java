/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package collection;

/**
 *
 * @author kanma
 */
public class Arraylistcon
{
    String name,dress,size;
    int age,price;
    Arraylistcon(String name,int age,String dress,String size,int price)
    {
      this.name=name;
      this.age=age;
      this.dress=dress;
      this.size=size;
      this.price=price;
    }
    public void print()
    {
        System.out.println("Your name is  :"+name);
        System.out.println("Your Age is  :"+age);
        System.out.println("Your Dressmodel is  :"+dress);
        System.out.println("Your size is  :"+size);
        System.out.println("Your Expected price is  :"+price);

    }
    
}
