package com.bishiyari.Bishiyari.placementRepo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.bishiyari.Bishiyari.placementModel.placementModel;
public interface placementRepo extends JpaRepository<placementModel, Long> {
}
