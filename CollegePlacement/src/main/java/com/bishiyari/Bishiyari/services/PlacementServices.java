package com.bishiyari.Bishiyari.services;


import java.util.List;

import com.bishiyari.Bishiyari.placementModel.placementModel;


public interface PlacementServices {

	    placementModel addPlacement(placementModel placement);

	    placementModel updatePlacement(placementModel placement);

	    placementModel searchPlacement(long id);

	    boolean cancelPlacement(long id);
	    
	    List<placementModel> getAllPlacements();
}
