package org.example.technicaltest.controller;

import lombok.RequiredArgsConstructor;
import org.example.technicaltest.entity.Document;
import org.example.technicaltest.model.DocumentRequest;
import org.example.technicaltest.model.DocumentStatus;
import org.example.technicaltest.model.DocumentStatusCountDto;
import org.example.technicaltest.service.DocumentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/document")
@RequiredArgsConstructor
public class DocumentController {

    @Autowired
    private DocumentService documentService;

    @PostMapping
    public Document create(@RequestBody DocumentRequest request) {
        return documentService.create(request);
    }

    @PutMapping("/{id}")
    public Document update( @PathVariable Integer id, @RequestBody DocumentRequest request) {
        return documentService.update(id, request);
    }

    @GetMapping("/{id}")
    public Document getById(@PathVariable Integer id) {
        return documentService.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        documentService.delete(id);
    }

    @GetMapping
    public Page<Document> search(
            @RequestParam(required = false) DocumentStatus status,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String keyword,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String direction
    ) {

        return documentService.search(
                status,
                category,
                keyword,
                page,
                size,
                sortBy,
                direction
        );
    }

    @GetMapping("/statistics/status")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<DocumentStatusCountDto>> countDocumentsByStatus() {
        return ResponseEntity.ok(
                documentService.countDocumentsByStatus()
        );
    }
}