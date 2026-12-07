package database.onetomany;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@NamedEntityGraph(name="Organization.withMembers",
        attributeNodes = @NamedAttributeNode("members") )
public class Organization {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String name;

    @OneToMany(mappedBy = "organization", cascade = CascadeType.ALL)
    private List<Member> members = new ArrayList<>();

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<Member> getMembers() {
        return members;
    }

    public void setMembers(List<Member> members) {
        this.members = members;
    }

    public void addMember(Member member){
        this.members.add(member);
        member.setOrganization(this);
    }
}
