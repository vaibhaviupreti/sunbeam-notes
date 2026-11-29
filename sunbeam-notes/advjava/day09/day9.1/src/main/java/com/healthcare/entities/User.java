package com.healthcare.entities;

import java.time.LocalDate;
import jakarta.persistence.*;//JPA
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity //to declare entity class - whose life cycle will be managed by Hibernate
@Table(name="users") //to specify table name
//lombok annotations
@NoArgsConstructor
@Getter
@Setter
@ToString(exclude = {"password","image"})

public class User {
	@Id //PK - constraint
	//For auto ID generation with extra constraint of auto_increment : MySQL
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	//to customize column name
	@Column(name="user_id")
	private Long userId;
	@Column(name="first_name",length = 30) //varchar(30)
	private String firstName;
	@Column(name="last_name",length = 30)
	private String lastName;
	@Column(unique = true,length = 50) //add UNIQUE constraint
	private String email;
	//not null constraint
	@Column(nullable = false)
	private String password;
//	@Transient //skips from persistence (i.e column will not be created )
//	private String confirmPassword;
	//Date , Calendar , GregorainCalendar - older Java API - @Temporal
	//no annotation required for modern java date times
	private LocalDate dob;
	@Column(name="reg_amount")
	private int regAmount;
	@Enumerated(EnumType.STRING) //column type - varchar | Enum 
	@Column(name="user_role")
	private UserRole userRole;
	@Column(unique = true,length = 14)
	private String phone;
	@Lob //column type - for Mysql : longblob
	private byte[] image;
	
	public User(String firstName, String lastName, String email, String password, LocalDate dob, int regAmount,
			UserRole userRole,String phone) {
		super();
		this.firstName = firstName;
		this.lastName = lastName;
		this.email = email;
		this.password = password;
		this.dob = dob;
		this.regAmount = regAmount;
		this.userRole = userRole;
		this.phone = phone;
	}
	}
