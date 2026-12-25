package br.com.agrostock.api.domain.item;

import br.com.agrostock.api.domain.store.Store;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "item")
@Entity
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class Item {
    @Id
    @GeneratedValue
    private UUID id;
    private String item;
    private String description;
    private String imageUrl;
    private Integer amount;
    private Integer value;
    private Boolean available;
    private LocalDateTime data;

    @ManyToOne
    @JoinColumn(name = "store_id")
    private Store store;


}
