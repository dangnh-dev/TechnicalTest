package org.example.technicaltest.service;

import lombok.RequiredArgsConstructor;
import org.example.technicaltest.entity.Document;
import org.example.technicaltest.model.CustomUserDetails;
import org.example.technicaltest.model.DocumentRequest;
import org.example.technicaltest.model.DocumentStatus;
import org.example.technicaltest.model.DocumentStatusCountDto;
import org.example.technicaltest.repository.DocumentRepository;
import org.example.technicaltest.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.nio.file.AccessDeniedException;
import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class DocumentService {

    private final DocumentRepository documentRepository;
    private final UserRepository userRepository;

    public Document create(DocumentRequest request) {

        CustomUserDetails currentUser = getCurrentUser();

        Document document = new Document();
        document.setCode(request.getCode());
        document.setTitle(request.getTitle());
        document.setDescription(request.getDescription());
        document.setStatus(request.getStatus());
        document.setCategory(request.getCategory());
        document.setCreatedBy(currentUser.getUser().getId());
        document.setCreatedAt(LocalDateTime.now());

        return documentRepository.save(document);
    }

    public Document update(Integer id, DocumentRequest request) {

        Document document = documentRepository.findById(id).orElseThrow(() -> new RuntimeException("Document not found"));

        CustomUserDetails currentUser = getCurrentUser();

        boolean isAdmin =
                currentUser.getAuthorities()
                        .stream()
                        .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        boolean isOwner = document.getCreatedBy() == (currentUser.getUser().getId());

        if (!isAdmin && !isOwner) {
            try {
                throw new AccessDeniedException("You cannot update this document");
            } catch (AccessDeniedException e) {
                throw new RuntimeException(e);
            }
        }

        document.setCode(request.getCode());
        document.setTitle(request.getTitle());
        document.setDescription(request.getDescription());
        document.setStatus(request.getStatus());
        document.setCategory(request.getCategory());

        return documentRepository.save(document);
    }

    public Document getById(int id) {

        Document document = documentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Document not found"));

        CustomUserDetails currentUser = getCurrentUser();

        boolean isAdmin =
                currentUser.getAuthorities()
                        .stream()
                        .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        boolean isOwner = document.getCreatedBy() == (currentUser.getUser().getId());

        if (!isAdmin && !isOwner) {
            try {
                throw new AccessDeniedException("You cannot view this document");
            } catch (AccessDeniedException e) {
                throw new RuntimeException(e);
            }
        }

        return document;
    }

    public void delete(int id) {

        CustomUserDetails currentUser = getCurrentUser();

        boolean isAdmin =
                currentUser.getAuthorities()
                        .stream()
                        .anyMatch(a -> a.getAuthority().equals("ROLE_ADMIN"));

        if (!isAdmin) {
            try {
                throw new AccessDeniedException("Only ADMIN can delete document");
            } catch (AccessDeniedException e) {
                throw new RuntimeException(e);
            }
        }

        documentRepository.deleteById(id);
    }

    public Page<Document> search(
            DocumentStatus status,
            String category,
            String keyword,
            int page,
            int size,
            String sortBy,
            String direction
    ) {

        Sort sort = direction.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();

        Pageable pageable =
                PageRequest.of(page, size, sort);

        return documentRepository.search(
                status,
                category,
                keyword,
                pageable
        );
    }

    public List<DocumentStatusCountDto> countDocumentsByStatus() {
        return documentRepository.countDocumentsByStatus();
    }

    private CustomUserDetails getCurrentUser() {

        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        return (CustomUserDetails) authentication.getPrincipal();
    }
}
