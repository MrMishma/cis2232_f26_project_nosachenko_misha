package ca.hccis.squash.controllers;

import ca.hccis.squash.repositories.VinylListingRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

/**
 * Controller for the home, chart and about pages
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
     * Show the home page.
     *
     * @return view for the home page
     * @author BJM (original), modified by Misha
     * @since 20220624
     */
    @RequestMapping("/")
    public String home() {
        return "index";
    }

    /**
     * Show a chart of the number of listings in each genre.
     *
     * @param model used to pass the listings to the page
     * @return view for the genre chart
     * @author Misha
     * @since 20261209
     */
    @RequestMapping("/chart")
    public String chart(Model model) {
        model.addAttribute("listings", _vinylListingRepository.findAll());
        return "other/chart";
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