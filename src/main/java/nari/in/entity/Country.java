package nari.in.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="COUNTRY")
public class Country {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE)
    @Column(name="COUNTRY_ID")
    private Integer countryId;
    @Column(name="COUNTRY_NAME")
    private String countryName;
}
