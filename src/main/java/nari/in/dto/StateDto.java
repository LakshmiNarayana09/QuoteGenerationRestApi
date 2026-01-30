package nari.in.dto;

import jakarta.persistence.criteria.CriteriaBuilder;
import lombok.Data;

@Data
public class StateDto {
    private Integer StateId;
    private String StateName;
}
