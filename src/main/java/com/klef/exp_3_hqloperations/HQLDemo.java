package com.klef.exp_3_hqloperations;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class HQLDemo {

public static void main(String[] args) {

Session session =
HibernateUtil.getSessionFactory().openSession();

Transaction tx = session.beginTransaction();

session.persist(new Product("Laptop","Electronics",75000,10));
session.persist(new Product("Mouse","Accessory",500,50));
session.persist(new Product("Keyboard","Accessory",1500,20));
session.persist(new Product("Printer","Electronics",8000,5));
session.persist(new Product("Monitor","Electronics",12000,8));

tx.commit();

System.out.println("Products Inserted");

Query<Product> q =
session.createQuery("from Product order by price asc",Product.class);

List<Product> list = q.list();

System.out.println("\nProducts Sorted by Price");

for(Product p:list)
{
System.out.println(p.getName()+" "+p.getPrice());
}

Query<Long> count =
session.createQuery("select count(*) from Product",Long.class);

System.out.println("\nTotal Products : "+count.uniqueResult());

session.close();

}

}