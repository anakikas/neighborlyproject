package fall26.neighborly.web;

import fall26.neighborly.domain.Announcement;
import fall26.neighborly.domain.AnnouncementRepository;
import fall26.neighborly.domain.AnnouncementTypeRepository;
import fall26.neighborly.domain.CategoryRepository;
import jakarta.validation.Valid;

import java.util.Optional;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;


@Controller 

public class NeighborlyController {


    private AnnouncementRepository announcementRepository;
    private CategoryRepository categoryRepository;
    private AnnouncementTypeRepository announcementTypeRepository;
    
    // constructor injection. 
    public NeighborlyController(AnnouncementRepository a, CategoryRepository c, AnnouncementTypeRepository at) {
        this.announcementRepository = a;
        this.categoryRepository = c;
        this.announcementTypeRepository = at;
    }

    //constructors//
    @RequestMapping(value = {"/", "/home"})
    public String homePage() {
        return "home"; //home.html
    }

    @RequestMapping(value = "/postlist")
    public String postPage(Model model, @RequestParam (required = false) Long typeId) {
        Iterable<Announcement> announcements = announcementRepository.findAll();
        if (typeId != null) {
            announcements = announcementRepository.findByAnnouncementTypeId (typeId);
        }
        model.addAttribute("announcements", announcements);
        model.addAttribute("types", announcementTypeRepository.findAll());
        model.addAttribute("selectedType", typeId);
        return "postlist"; //postlist.html
    }
    
    //Add
    @RequestMapping(value = "/add")
    public String addAnnouncement( Model model){
        model.addAttribute("announcement", new Announcement());
        model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("types", announcementTypeRepository.findAll());
        return "addeditpost"; //addeditpost.html
    }


    // Edit
    @RequestMapping(value = "/edit/{id}")
    public String edit(@PathVariable("id") Long announcementId, Model model){
	    model.addAttribute("announcement", announcementRepository.findById(announcementId).orElse(new Announcement()));
	    model.addAttribute("categories", categoryRepository.findAll());
        model.addAttribute("types", announcementTypeRepository.findAll());
	    return "addeditpost"; //addeditpost.html
    }

    //Save
    @PostMapping("/save")
    public String save(@Valid Announcement announcement , BindingResult bindingResult, Model model){
        if (bindingResult.hasErrors()) {
        return "addeditpost"; //addeditpost.html
        }
        announcementRepository.save(announcement);
        return "redirect:/postlist"; //postlist.html
    }

    //Delete
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long announcementId, Model model) {
	    announcementRepository.deleteById(announcementId);
	    return "redirect:/postlist"; //postlist.html
    }


}


