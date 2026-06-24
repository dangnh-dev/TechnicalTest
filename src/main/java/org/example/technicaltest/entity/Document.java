package org.example.technicaltest.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.example.technicaltest.model.DocumentStatus;

import java.time.LocalDateTime;

@Getter
@Setter
@Entity
@AllArgsConstructor
@NoArgsConstructor
public class Document {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private int id;
    private String code;
    private String title;
    private String description;
    private String category;
    @Enumerated(EnumType.STRING)
    private DocumentStatus status;
    private LocalDateTime createdAt;
    private int createdBy;
    private String fileName;
}
