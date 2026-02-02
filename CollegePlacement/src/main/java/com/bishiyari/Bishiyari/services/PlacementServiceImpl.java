package com.bishiyari.Bishiyari.services;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bishiyari.Bishiyari.placementModel.placementModel;
import com.bishiyari.Bishiyari.placementRepo.placementRepo;


@Service
public class PlacementServiceImpl implements PlacementServices {

	
	
	    @Autowired
	    private placementRepo placementRepository;

	    @Override
	    public placementModel addPlacement(placementModel placement) {
	        return placementRepository.save(placement);
	    }

	    @Override
	    public placementModel updatePlacement(placementModel placement) {

	        placementModel existing =
	                placementRepository.findById(placement.getId())
	                        .orElseThrow(() -> new RuntimeException("Placement not found"));

	        existing.setName(placement.getName());
	        existing.setDate(placement.getDate());
	        existing.setQualification(placement.getQualification());
	        existing.setYear(placement.getYear());
	        existing.setCollege(placement.getCollege());

	        return placementRepository.save(existing);
	    }

	    @Override
	    public placementModel searchPlacement(long id) {
	        Optional<placementModel> placement = placementRepository.findById(id);
	        return placement.orElse(null);
	    }

	    @Override
	    public boolean cancelPlacement(long id) {
	        if (placementRepository.existsById(id)) {
	            placementRepository.deleteById(id);
	            return true;
	        }
	        return false;
	    }
	        
	        @Override
	        public List<placementModel> getAllPlacements() {
	            return placementRepository.findAll();
	    
	}

}
