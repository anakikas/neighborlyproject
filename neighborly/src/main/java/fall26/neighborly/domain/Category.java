package fall26.neighborly.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;


@Entity 
public class Category {


    @Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	private Long id;
    private String name;

    @JsonIgnore 
    @OneToMany(mappedBy = "category")
    private List<Announcement> announcements;


    public Category() {}


    public Category(String name) {
		this.name = name;
    }


    public Long getId() {
        return id;
    }
    public String getName() {
        return name;
    }
    public List<Announcement> getAnnouncements() {
        return announcements;
    }

    public void setId(Long id) {
        this.id = id;
    }
    public void setName(String name) {
        this.name = name;
    }
    public void setAnnouncements(List<Announcement> announcements) {
        this.announcements = announcements;
    }    

}
