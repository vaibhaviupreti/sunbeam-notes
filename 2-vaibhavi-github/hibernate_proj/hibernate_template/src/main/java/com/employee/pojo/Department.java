package com.employee.pojo;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.*;
import lombok.NoArgsConstructor;
import lombok.ToString;

@AttributeOverride(name = "id", column = @Column(name="user_id"))
@Entity
@Table
@NoArgsConstructor
@Getter
@Setter
@ToString(callSuper = true)

public class Department extends BaseEntity{
//	id , creation date , last updated,
//	name(unique) , location	
	private String name;
	private String location;

}
