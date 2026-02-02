package com.bishiyari.Bishiyari.collegeEntity;
import jakarta.persistence.*;

@Entity
@Table(name = "colleges")
public class College {
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String collegeName;
	    private String location;
		public College() {
			super();
		}
		public College(Long id, String collegeName, String location) {
			super();
			this.id = id;
			this.collegeName = collegeName;
			this.location = location;
		}
		public Long getId() {
			return id;
		}
		public void setId(Long id) {
			this.id = id;
		}
		public String getCollegeName() {
			return collegeName;
		}
		public void setCollegeName(String collegeName) {
			this.collegeName = collegeName;
		}
		public String getLocation() {
			return location;
		}
		public void setLocation(String location) {
			this.location = location;
		}
}
