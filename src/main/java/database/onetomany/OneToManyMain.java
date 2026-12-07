package database.onetomany;

import jakarta.persistence.*;

import java.util.List;
import java.util.Map;

public class OneToManyMain {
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

            //addOrganizationAndMembers(em);
            //Read member and its organization
//            Member member = em.find(Member.class, 5);
//            IO.println("Member name: " + member.getName());
//            IO.println("Organization: " + member.getOrganization().getName());

            //Read organization and all its members
            //readUsingNamedEntityGraph(em);
            //readUsingDynamicEntityGraph(em);
            //readUsingJoinFetch(em);
            List<Organization> organizations = em.createQuery(
                    "select o from Organization o",
                    Organization.class).getResultList();
            for (var o : organizations) {
                IO.println("Org: " + o.getName());
                for (var m : o.getMembers()) {
                    IO.println("  Member: " + m.getName());
                }
                IO.println("=======");
            }

        }
    }

    private static void readUsingJoinFetch(EntityManager em) {
        List<Organization> organizations = em.createQuery(
                "select o from Organization o join fetch o.members",
                Organization.class).getResultList();
        for (var o : organizations) {
            IO.println("Org: " + o.getName());
            for (var m : o.getMembers()) {
                IO.println("  Member: " + m.getName());
            }
            IO.println("=======");
        }
    }

    private static void readUsingDynamicEntityGraph(EntityManager em) {
        EntityGraph<Organization> graph = em.createEntityGraph(Organization.class);
        graph.addAttributeNode("members");

        Organization organization = em.find(Organization.class, 2,
                Map.of("jakarta.persistence.fetchgraph", graph));
        IO.println("Org: " + organization.getName());
        for (var m : organization.getMembers()) {
            IO.println("Member: " + m.getName());
        }
    }

    private static void readUsingNamedEntityGraph(EntityManager em) {
        EntityGraph<?> graph = em.getEntityGraph("Organization.withMembers");
        Organization organization = em.find(Organization.class, 2,
                Map.of("jakarta.persistence.fetchgraph", graph));
        IO.println("Org: " + organization.getName());
        for (var m : organization.getMembers()) {
            IO.println("Member: " + m.getName());
        }
    }

    private static void addOrganizationAndMembers(EntityManager em) {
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
