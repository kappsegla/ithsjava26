package database.manytomany;

import jakarta.persistence.*;

import java.util.List;
import java.util.Map;

public class ManyToManyMain {
    static void main(String[] args) {
        PersistenceConfiguration config = new PersistenceConfiguration("mysql")
                .managedClass(database.manytomany.Organization.class)
                .managedClass(database.manytomany.Member.class)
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



            em.getTransaction().commit();
        }
    }
}
