package ca.hccis.squash.controllers;

import ca.hccis.squash.bo.VinylListingBO;
import ca.hccis.squash.entity.ReportVinyl;
import ca.hccis.squash.jpa.entity.VinylListing;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import jakarta.servlet.http.HttpSession;

import java.util.ArrayList;

/**
 * Controller to administer reports of the project.
 *
 * @author BJM
 * @since 20251009
 */
@Controller
@RequestMapping("/report")
public class ReportController {

    private static final Logger logger = LoggerFactory.getLogger(ReportController.class);

    /**
     * Send the user to list of reports view.
     *
     * @param model
     * @param session
     * @return To the appropriate view
     * @author BJM
     * @since 20251009
     */
    @RequestMapping("")
    public String home(Model model, HttpSession session) {

        logger.info("Running the reports controller base method");
        return "report/list";
    }

    /**
     * Send the user to the seller name report input view.
     *
     * @param model
     * @return view for the seller name report
     * @author Misha
     * @since 20261002
     */
    @RequestMapping("/vinyl/seller")
    public String reportVinylSeller(Model model) {
        logger.info("Running the reports controller vinyl seller method");
        model.addAttribute("reportInput", new ReportVinyl());
        return "report/reportVinylSeller";
    }

    /**
     * Process the seller name report.
     *
     * @param model
     * @param reportVinyl Object containing the inputs for the report
     * @return view to show the report results
     * @author Misha
     * @since 20261002
     */
    @RequestMapping("/vinyl/seller/submit")
    public String reportVinylSellerSubmit(Model model, @ModelAttribute("reportInput") ReportVinyl reportVinyl) {

        //Run the report using jdbc and write the results to a file
        VinylListingBO vinylListingBO = new VinylListingBO();
        ArrayList<VinylListing> listings = vinylListingBO.processSelectAllBySellerName(reportVinyl.getSellerName());
        reportVinyl.setVinylListings(listings);

        //Add a message in case the report does not contain any data
        if (listings.isEmpty()) {
            model.addAttribute("message", "No vinyl listings found for that seller");
        }

        //Put object in model so it can be used on the view (html)
        model.addAttribute("reportInput", reportVinyl);

        return "report/reportVinylSeller";
    }
}
