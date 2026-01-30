package nari.in.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name="STATE")
public class State {

    @Id
    @GeneratedValue(strategy= GenerationType.SEQUENCE)
    @Column(name="STATE_ID")
    private Integer stateId;

    @Column(name="STATE_NAME")
    private String stateName;

    @ManyToOne
    @JoinColumn(name="countryId")
    private Country country;
}
