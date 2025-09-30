package souradippatra.Spring_Lucene_Search_Engine.controller;

import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import souradippatra.Spring_Lucene_Search_Engine.dto.DocumentRequest;
import souradippatra.Spring_Lucene_Search_Engine.entity.DocumentEntity;
import souradippatra.Spring_Lucene_Search_Engine.service.DocumentService;


@RestController
@RequestMapping("/api/documents")
public class DocumentController {

    private final DocumentService service;

    public DocumentController(DocumentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DocumentEntity> addDocument(@Valid @RequestBody DocumentRequest request) throws Exception {
        return ResponseEntity.ok(service.addDocument(request));
    }

    @GetMapping("/search")
    public ResponseEntity<Page<DocumentEntity>> searchDocuments(
            @RequestParam String q,
            @PageableDefault(size = 10, sort = "id", direction = Sort.Direction.ASC) Pageable pageable
    ) throws Exception {
        return ResponseEntity.ok(service.search(q, pageable));
    }

}
