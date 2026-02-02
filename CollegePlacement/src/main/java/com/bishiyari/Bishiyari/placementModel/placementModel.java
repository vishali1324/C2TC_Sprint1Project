package com.bishiyari.Bishiyari.placementModel;

import java.time.LocalDate;

import com.bishiyari.Bishiyari.collegeEntity.College;

import jakarta.persistence.*;

@Entity
@Table(name = "Placements")

public class placementModel {

	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String name;

	    @ManyToOne
	    @JoinColumn(name = "college_id")
	    private College college;

	    private LocalDate date;

	    private String qualification;

	    private int year;

		public placementModel() {
			super();
		}

		public placementModel(Long id, String name, College college, LocalDate date, String qualification, int year) {
			super();
			this.id = id;
			this.name = name;
			this.college = college;
			this.date = date;
			this.qualification = qualification;
			this.year = year;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getName() {
			return name;
		}

		public void setName(String name) {
			this.name = name;
		}

		public College getCollege() {
			return college;
		}

		public void setCollege(College college) {
			this.college = college;
		}

		public LocalDate getDate() {
			return date;
		}

		public void setDate(LocalDate date) {
			this.date = date;
		}

		public String getQualification() {
			return qualification;
		}

		public void setQualification(String qualification) {
			this.qualification = qualification;
		}

		public int getYear() {
			return year;
		}

		public void setYear(int year) {
			this.year = year;
		}

}
