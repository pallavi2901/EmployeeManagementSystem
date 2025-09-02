/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pallavi.employeemanagementsystem;

/**
 *
 * @author K.pallavi
 */
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
public class App 
{
    public static void main( String[] args )
    {
    	SessionFactory factory=new Configuration().configure("hibernate.cfg.xml").buildSessionFactory();
    	Employee e1=new Employee();
    	e1.setEid(12
        );
    	e1.setName("Pallavi");
    	e1.setSalary(120000);
    	Session session=factory.openSession();
    	Transaction tx=session.beginTransaction();
    	session.persist(e1);
    	tx.commit();
    	factory.close();
        System.out.println( "Hello Vignan!" );
    }
}

