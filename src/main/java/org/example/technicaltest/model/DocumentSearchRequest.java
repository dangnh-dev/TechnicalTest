package org.example.technicaltest.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DocumentSearchRequest {

    private String keyword;

    private DocumentStatus status;

    private String category;

    private int page = 0;

    private int size = 10;

    private String sortBy = "id";

    private String sortDirection = "asc";
}