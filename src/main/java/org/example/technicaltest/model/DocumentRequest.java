package org.example.technicaltest.model;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentRequest {

    private String code;
    private String title;
    private String description;
    private String category;
    private DocumentStatus status;
}