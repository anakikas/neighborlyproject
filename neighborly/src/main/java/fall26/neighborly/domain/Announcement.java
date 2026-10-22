package fall26.neighborly.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.validation.constraints.Size;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;



@Entity
public class Announcement {

    @Id
	@GeneratedValue(strategy=GenerationType.AUTO)
	
	private Long id;
	
	@NotBlank(message = "Title required")
	@Size(min = 4, max = 40)
	private String title;
	
	@NotBlank(message = "Description required")
	@Size(max = 200)
	private String description;
	
	private String status;
	
	private String date;

	@NotNull (message = "Choose category")
	@ManyToOne 
	@JoinColumn (name = "category_id")
	private Category category;
	
	@NotNull (message = "Choose type")
	@ManyToOne 
	@JoinColumn (name = "announcement_type_id")
	private AnnouncementType announcementType;

    public Announcement() {}
	
	public Announcement(String title, String description,String status, String date) 
		
		{
		this.title = title;
		this.description = description;
		this.status = status;
		this.date = date;

	}

	//setters//

	public void setId(Long id) {
		this.id = id;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setAnnouncementType(AnnouncementType announcementType) {
		this.announcementType = announcementType;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public void setDate(String date) {
		this.date = date;
	}

	public void setCategory(Category category) {
		this.category = category;
	}




	//getters//

	public Long getId() {
		return id;
	}

	public String getTitle() {
		return title;
	}

	public String getDescription() {
		return description;
	}

	public AnnouncementType getAnnouncementType() {
		return announcementType;
	}

	public String getStatus() {
		return status;
	}

	public String getDate() {
		return date;
	}
	
	public Category getCategory() {
		return category;
	}

}
