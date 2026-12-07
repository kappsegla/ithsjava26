package database.manytomany;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;

public class ManyToManyMain {
    static void main(String[] args) {
        PersistenceConfiguration config = new PersistenceConfiguration("mysql")
                .managedClass(Organization.class)
                .managedClass(Member.class)
                .property("hibernate.show_sql", "true")
                .property("hibernate.format_sql", "true")
                .property("hibernate.highlight_sql", "true")
                .property("hibernate.hbm2ddl.auto", "update")
                .property("jakarta.persistence.jdbc.url", System.getenv("MYSQL_URL"))
                .property("jakarta.persistence.jdbc.user", System.getenv("MYSQL_USER"))
                .property("jakarta.persistence.jdbc.password", System.getenv("MYSQL_PASS"));

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(config);
             EntityManager em = emf.createEntityManager()) {
            //addOrgzAndMembers(em);
            em.getTransaction().begin();
              Member member = new Member();
              member.setName("Långben");
              em.persist(member);

              Organization org = em.find(Organization.class, 2);
              org.addMember(member);
            em.getTransaction().commit();
        }
    }

    private static void addOrgzAndMembers(EntityManager em) {
        em.getTransaction().begin();
        Member member1 = new Member();
        member1.setName("Kalle");
        Member member2 = new Member();
        member2.setName("Anna");
        em.persist(member1);
        em.persist(member2);

        Organization org1 = new Organization();
        org1.setName("Skånes löpare");
        em.persist(org1);
        Organization org2 = new Organization();
        org2.setName("Smålands slalomklubb");
        em.persist(org2);

        org1.addMember(member1);
        org2.addMember(member1);
        org2.addMember(member2);

        em.getTransaction().commit();
    }
}
