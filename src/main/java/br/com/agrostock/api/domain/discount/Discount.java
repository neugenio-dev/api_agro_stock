package br.com.agrostock.api.domain.discount;

import br.com.agrostock.api.domain.item.Item;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.UUID;

@Entity
@Table(name = "discount")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Discount {
    @Id
    @GeneratedValue
    private UUID id;
    private Integer value;
    private LocalDateTime valid;

    @ManyToOne
    @JoinColumn(name = "item_id")
    private Item item;


}
