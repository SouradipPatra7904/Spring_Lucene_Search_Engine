package souradippatra.Spring_Lucene_Search_Engine.controller;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import souradippatra.Spring_Lucene_Search_Engine.dto.DocumentRequest;
import souradippatra.Spring_Lucene_Search_Engine.entity.DocumentEntity;
import souradippatra.Spring_Lucene_Search_Engine.service.DocumentService;

import java.util.List;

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
    public ResponseEntity<List<DocumentEntity>> searchDocuments(
            @RequestParam String q,
            @RequestParam(defaultValue = "10") int limit) throws Exception {
        return ResponseEntity.ok(service.search(q, limit));
    }
}
