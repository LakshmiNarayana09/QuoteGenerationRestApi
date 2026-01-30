package nari.in.entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import lombok.Data;

@Entity
@Data
@Table(name="USER34")
public class User {
	
	@Id
	@GeneratedValue(strategy=GenerationType.SEQUENCE)
	private Integer id;
	
	private String name;
	
	private String email;
	
	private String pwd;

	private String pwdUpdated;
	
	private Long phno;

	@ManyToOne
	@JoinColumn(name="countryId")
	private Country country;

	@ManyToOne
	@JoinColumn(name="stateId")
	private State state;

	@ManyToOne
	@JoinColumn(name="cityId")
	private City city;

	@CreationTimestamp
	@Column(updatable=false)
	private LocalDateTime createdDate;
	
	@UpdateTimestamp
	@Column(insertable=false)
	private LocalDateTime updatedDate;

}
