package org.example.technicaltest.repository;

import org.example.technicaltest.entity.Document;
import org.example.technicaltest.model.DocumentStatus;
import org.example.technicaltest.model.DocumentStatusCountDto;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface DocumentRepository extends JpaRepository<Document, Integer> {
    @Query("""
    SELECT d
    FROM Document d
    WHERE (:status IS NULL OR d.status = :status)
      AND (:category IS NULL OR d.category = :category)
      AND (
            :keyword IS NULL
            OR LOWER(d.title) LIKE LOWER(CONCAT('%', :keyword, '%'))
            OR LOWER(d.code) LIKE LOWER(CONCAT('%', :keyword, '%'))
      )
    """)
    Page<Document> search(
            @Param("status") DocumentStatus status,
            @Param("category") String category,
            @Param("keyword") String keyword,
            Pageable pageable
    );

    @Query("""
    SELECT new org.example.technicaltest.model.DocumentStatusCountDto(
        d.status,
        COUNT(d)
    )
    FROM Document d
    GROUP BY d.status
""")
    List<DocumentStatusCountDto> countDocumentsByStatus();
}