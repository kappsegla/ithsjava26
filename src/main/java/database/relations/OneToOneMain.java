package database.relations;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceConfiguration;

public class OneToOneMain {


    static void main() {
        PersistenceConfiguration config = new PersistenceConfiguration("mysql")
                .managedClass(User.class)
                .managedClass(Profile.class)
                .property("hibernate.show_sql", "true")
                .property("hibernate.format_sql", "true")
                .property("hibernate.highlight_sql", "true")
                .property("jakarta.persistence.jdbc.url", System.getenv("MYSQL_URL"))
                .property("jakarta.persistence.jdbc.user", System.getenv("MYSQL_USER"))
                .property("jakarta.persistence.jdbc.password", System.getenv("MYSQL_PASS"));

        try (EntityManagerFactory emf = Persistence.createEntityManagerFactory(config);
             EntityManager em = emf.createEntityManager()) {

            //Spara User och Profile
//            em.getTransaction().begin();
//                User user = new User();
//                user.setUserName("martin");
//                Profile profile = new Profile();
//                profile.setBio("Java coder from Sweden");
//                user.setProfile(profile);
//                profile.setUser(user);
//
//                em.persist(profile);
//                em.persist(user);
//            em.getTransaction().commit();

            //Läsa User och Profile
            User user1 = em.find(User.class, 1);
            IO.println(user1.getId() + " " + user1.getUserName() +
                    " " + user1.getProfile().getBio() );


        }
    }

}
