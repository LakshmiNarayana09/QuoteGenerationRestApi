package nari.in.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="CITY")
public class City {
    @Id
    @GeneratedValue(strategy=GenerationType.SEQUENCE)
    @Column(name="CITY_ID")
    private Integer cityId;
    @Column(name="CITY_NAME")
    private String cityName;

    @ManyToOne
    @JoinColumn(name="stateId")
    private State state;
}
