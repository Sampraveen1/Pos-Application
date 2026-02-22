package com.fullstack.model;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Branch {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String branchName;

    private String address;

    private String phone;

    private String email;

    @ElementCollection   // it create a separate table in the database
    private List<String> workingDays;

   private LocalTime openTime;

   private LocalTime closeTime;

   private LocalDateTime createAt;

   private LocalDateTime updateAt;

   @ManyToOne
   private Store store;

   @OneToOne(cascade = CascadeType.REMOVE)
   private User manager;

   @PrePersist
   protected void onCreate(){
       createAt = LocalDateTime.now();
   }

   @PreUpdate
   protected void onUpdate(){
       updateAt = LocalDateTime.now();
   }



}
