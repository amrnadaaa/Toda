package com.example.demo.entity;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "_item", indexes = {

        @Index(name = "idx_title_user", columnList = "_title, _user_id", unique = true)
})
public class ItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "_title", nullable = false)
    private String title;

    @Column(name = "_user_id", nullable = false)
    private Long userId;
    @OneToOne(cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    @JoinColumn(name = "item_details_id", nullable = false)
    private ItemDetailsEntity itemDetails;

}
