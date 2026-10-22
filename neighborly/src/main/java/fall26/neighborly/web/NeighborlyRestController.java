package fall26.neighborly.web;

import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import fall26.neighborly.domain.Announcement;
import fall26.neighborly.domain.AnnouncementRepository;
import jakarta.validation.Valid;


@RequestMapping("/api/announcements") // linkki REST apille
@RestController
public class NeighborlyRestController {

    private AnnouncementRepository announcementRepository;

	public NeighborlyRestController(AnnouncementRepository announcementRepository) {
		this.announcementRepository = announcementRepository;
	}


    //haen kaikki ilmoitukset
	@GetMapping
    public Iterable<Announcement> findAllAnnouncements() {
        return announcementRepository.findAll();
    }
    
    //haen tietty ilmoitus idn avulla
    @GetMapping("/{id}")
    public Optional<Announcement> findById(@PathVariable("id") Long announcementId) {
        return announcementRepository.findById(announcementId);
    }

    // lisään uusi ilmoitus
    @PostMapping
    public Announcement saveAnnouncement(@Valid @RequestBody Announcement announcement) {
        return announcementRepository.save(announcement);
    }

    // tallentaa uutta tietoa ilmoituksesta
    @PutMapping("/{id}")
    public Announcement saveEditedAnnouncement(@Valid @RequestBody Announcement editedAnnouncement, @PathVariable Long id) {
		editedAnnouncement.setId(id);
		return announcementRepository.save(editedAnnouncement);
	}
    @DeleteMapping("/{id}")
    public Iterable<Announcement> deleteAnnouncement(@PathVariable Long id) {      
        announcementRepository.deleteById(id);
        return announcementRepository.findAll();
    }

}
