package com.healthcare.entities;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.CascadeType;
import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

//JPA 
@Entity
@Table(name = "patients")
@AttributeOverride(name = "id", column = @Column(name = "patient_id"))
//Lombok
@NoArgsConstructor
@Getter
@Setter
/*
 * Gavin King - Project Tip Exclude association based fields from toString - In
 * a bi directional association , it will cause recursion (StackOverflowError
 * !!!!!)
 */
@ToString(exclude = {"userDetails","diagTests"})
public class Patient extends BaseEntity {
	@Enumerated(EnumType.STRING)
	@Column(name = "blood_group")
	private BloodGroup bloodGroup;
	@Enumerated(EnumType.STRING)
	private Gender gender;
	@Column(name="family_history",length = 500)
	private String familyHistory;
	// Patient HAS-A User (details) Patient 1----->1 User Details
	@OneToOne(cascade = CascadeType.ALL/* ,fetch = FetchType.LAZY */)//mandatory - o.w MappingException
	@JoinColumn(name="user_id",nullable = false)//to specify FK col name & not null constraint
	private User userDetails;
	/*
	 * Patient(s) HAS-A DiagTest(s)
        Patient m---->m DiagTest
	 */
	@ManyToMany //mandatory annotation
	/*
	 * To customize name of link table & its col names
	 */
	@JoinTable(name="patient_diag_tests"
	,joinColumns = @JoinColumn(name="patient_id",nullable = false)
	,inverseJoinColumns = @JoinColumn(name="test_id",nullable = false))
	private Set<DiagTest> diagTests=new HashSet<>();
	
	//Patient 1 HAS-A *Health Issues  (collection of Basic Value type)
	@ElementCollection //mandatory , otherwise in earlier versions - hibernate throws MappingException OR create a column type json
	@CollectionTable(name="patient_health_issues",joinColumns = @JoinColumn(name="patient_id"))
	@Column(name="health_issue")
	private List<String> healthIssues=new ArrayList<>();
	
	//parameterized ctor
	public Patient(BloodGroup bloodGroup, Gender gender, String familyHistory) {
		super();
		this.bloodGroup = bloodGroup;
		this.gender = gender;
		this.familyHistory = familyHistory;
	}
	
}
