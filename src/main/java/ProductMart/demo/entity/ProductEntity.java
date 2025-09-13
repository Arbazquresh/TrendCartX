package ProductMart.demo.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Data

public class ProductEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)

    private int id;

    private String productName;
    private String productDetails;
    private double productPrice;
    private int productQty;

    private boolean isActive;
    private String createdBy;
    private LocalDateTime createdDate;
    private String updatedBy;
    private LocalDateTime updatedDateTime;


}
