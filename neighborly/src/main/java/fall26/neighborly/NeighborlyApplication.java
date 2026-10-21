package fall26.neighborly;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import fall26.neighborly.domain.Announcement;
import fall26.neighborly.domain.AnnouncementRepository;
import fall26.neighborly.domain.AnnouncementType;
import fall26.neighborly.domain.AnnouncementTypeRepository;
import fall26.neighborly.domain.AppUser;
import fall26.neighborly.domain.AppUserRepository;
import fall26.neighborly.domain.CategoryRepository;
import fall26.neighborly.domain.Category;

@SpringBootApplication
public class NeighborlyApplication {

	public static void main(String[] args) {
		SpringApplication.run(NeighborlyApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(AppUserRepository uRepository,AnnouncementRepository announcements, CategoryRepository categories, AnnouncementTypeRepository types, BCryptPasswordEncoder encoder) {
	return (args) -> {
	  
		// Demo data
	  
		AppUser user1 = new AppUser("user", encoder.encode("user"), "USER");
		AppUser user2 = new AppUser("admin", encoder.encode("admin"), "ADMIN");
		uRepository.save(user1);
		uRepository.save(user2);
	 
	  AnnouncementType helpwanted = new AnnouncementType("Help wanted");
	  types.save(helpwanted);

	  AnnouncementType helpoffered = new AnnouncementType("Help offered");
	  types.save(helpoffered);
	 
	  Category pets = new Category("Pets");
	  categories.save(pets);

	  Category babysitting = new Category("Baby Sitting");
	  categories.save(babysitting);

	  Category garden = new Category("Garden");
	  categories.save(garden);


	  Announcement dogwalking = new Announcement ("Looking for dog walker", "I need help with walking my dog.",   "Active", "2026-09-18" );
	  dogwalking.setCategory (pets);
	  dogwalking.setAnnouncementType(helpwanted);
	  announcements.save(dogwalking);

	  Announcement babysitter = new Announcement ("Looking for baby sitter", "I need someone who can take 2 hours per day with my 1 year old baby girl.",   "Closed", "2026-09-20" );
	  babysitter.setCategory (babysitting);
	  babysitter.setAnnouncementType(helpwanted);
	  announcements.save(babysitter);

	  Announcement gardener = new Announcement ("Help with your garden", "I am available to help with your garden for a small fee.",   "Active", "2026-09-18" );
	  gardener.setCategory (garden);
	  gardener.setAnnouncementType(helpoffered);
	  announcements.save(gardener);	
	};
}

}
