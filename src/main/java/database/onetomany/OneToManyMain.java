package database.onetomany;

import database.relations.Profile;
import database.relations.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;

public class OneToManyMain {
    static void main() {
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

             em.getTransaction().begin();
             Organization org1 = new Organization();
             org1.setName("Smålands slalomklubb");

             Member member1 = new Member();
             member1.setName("Anna");
             Member member2 = new Member();
             member2.setName("Mats");

             org1.addMember(member1);
             org1.addMember(member2);

             em.persist(org1);

             em.getTransaction().commit();
        }
    }
}
