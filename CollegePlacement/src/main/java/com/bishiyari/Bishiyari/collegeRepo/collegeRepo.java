package com.bishiyari.Bishiyari.collegeRepo;
import org.springframework.data.jpa.repository.JpaRepository;
import com.bishiyari.Bishiyari.collegeEntity.College;
public interface collegeRepo extends JpaRepository<College, Long> {
	}
