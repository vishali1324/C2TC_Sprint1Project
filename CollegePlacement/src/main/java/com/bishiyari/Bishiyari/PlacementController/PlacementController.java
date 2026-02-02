package com.bishiyari.Bishiyari.PlacementController;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.bishiyari.Bishiyari.collegeEntity.College;
import com.bishiyari.Bishiyari.collegeRepo.collegeRepo;
import com.bishiyari.Bishiyari.placementModel.placementModel;
import com.bishiyari.Bishiyari.services.PlacementServices;

@RestController
@RequestMapping("/placements")
public class PlacementController {

	    @Autowired
	    private PlacementServices placementService;
	   @GetMapping
	    public List<placementModel> getPlacements() {
	        return placementService.getAllPlacements();
	    }

	    @PostMapping
	    public placementModel addPlacement(@RequestBody placementModel placement) {
	        return placementService.addPlacement(placement);
	    }

	    @PutMapping("/{id}")
	    public placementModel updatePlacement(
	            @PathVariable long id,
	            @RequestBody placementModel placement) {

	        placement.setId(id);
	        return placementService.updatePlacement(placement);
	    }

	    @PutMapping
	    public placementModel updatePlacement(@RequestBody placementModel placement) {
	        return placementService.updatePlacement(placement);
	    }

	    @GetMapping("/{id}")
	    public placementModel getPlacement(@PathVariable long id) {
	        return placementService.searchPlacement(id);
	    }

	    @DeleteMapping("/{id}")
	    public boolean cancelPlacement(@PathVariable long id) {
	        return placementService.cancelPlacement(id);
	    
	}
	    
	    @RestController
	    @RequestMapping("/colleges")
	    public class CollegeController {

	        @Autowired
	        private collegeRepo collegeRepository;

	        @GetMapping
	        public List<College> getAllColleges() {
	            return collegeRepository.findAll();
	        }

	        @PostMapping
	        public College addCollege(@RequestBody College college) {
	            return collegeRepository.save(college);
	        }

	        @GetMapping("/{id}")
	        public College getCollege(@PathVariable Long id) {
	            return collegeRepository.findById(id).orElse(null);
	        }
	    }


}
