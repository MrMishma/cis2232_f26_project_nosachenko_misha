package ca.hccis.squash.controllers;

import ca.hccis.squash.repositories.VinylListingRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controller for the home and about pages.
 *
 * @author BJM (original), modified by Misha
 * @since 20220624
 */
@Controller
public class BaseController {

    private final VinylListingRepository _vinylListingRepository;

    public BaseController(VinylListingRepository vinylListingRepository) {
        _vinylListingRepository = vinylListingRepository;
    }

    /**
     * Show the home page with a chart of the current listings.
     *
     * @param model used to pass the listings to the page
     * @return view for the home page
     * @author Misha
     * @since 20261207
     */
    @RequestMapping("/")
    public String home(Model model) {
        model.addAttribute("listings", _vinylListingRepository.findAll());
        return "index";
    }

    /**
     * Show the about page.
     *
     * @return view for the about page
     * @author BJM
     * @since 20220624
     */
    @RequestMapping("/about")
    public String about() {
        return "other/about";
    }
}