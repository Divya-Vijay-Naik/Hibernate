package Unidirection;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

public class Mainclass {
    public static void main(String[] args) {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("dev");
        EntityManager em = emf.createEntityManager();
        EntityTransaction et = em.getTransaction();

        Department d1 = new Department();
        d1.setDept_no(10);
        d1.setDept_name("Finance");
        d1.setDept_loc("Bangalore");

        Employee e1 = new Employee();
        e1.setEmp_id(101);
        e1.setEmp_name("Divya");
        e1.setSal(30000);
        e1.setD(d1);

        Employee e2 = new Employee();
        e2.setEmp_id(102);
        e2.setEmp_name("Vijay");
        e2.setSal(35000);
        e2.setD(d1);

        et.begin();
        em.persist(d1);
        em.persist(e1);
        em.persist(e2);
        et.commit();

        System.out.println("Data inserted successfully!");
    }
}
