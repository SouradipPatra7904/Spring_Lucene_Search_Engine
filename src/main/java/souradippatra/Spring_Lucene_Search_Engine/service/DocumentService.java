package souradippatra.Spring_Lucene_Search_Engine.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import souradippatra.Spring_Lucene_Search_Engine.dto.DocumentRequest;
import souradippatra.Spring_Lucene_Search_Engine.entity.DocumentEntity;
import souradippatra.Spring_Lucene_Search_Engine.repository.DocumentRepository;
import souradippatra.Spring_Lucene_Search_Engine.search.LuceneService;

import java.util.List;

@Service
public class DocumentService {

    private final DocumentRepository repository;
    private final LuceneService luceneService;

    public DocumentService(DocumentRepository repository, LuceneService luceneService) {
        this.repository = repository;
        this.luceneService = luceneService;
    }

    public DocumentEntity getById(Long id) throws Exception {
        return repository.findById(id)
            .orElseThrow(() -> new Exception("Document not found with id " + id));
    }


    @Transactional
    public DocumentEntity addDocument(DocumentRequest request) throws Exception {
        DocumentEntity entity = DocumentEntity.builder()
                .title(request.getTitle())
                .content(request.getContent())
                .author(request.getAuthor())
                .build();
        DocumentEntity saved = repository.save(entity);

        // Index in Lucene
        luceneService.indexDocument(saved.getId(), saved.getTitle(), saved.getContent(), saved.getAuthor());
        return saved;
    }

    public Page<DocumentEntity> search(String query, Pageable pageable) throws Exception {
        List<Long> ids = luceneService.searchDocuments(query, pageable.getPageSize());
        List<DocumentEntity> docs = repository.findAllById(ids);

        // Manual paging is required since Lucene returns a flat list
        int start = (int) pageable.getOffset();
        int end = Math.min(start + pageable.getPageSize(), docs.size());
        List<DocumentEntity> pagedDocs = docs.subList(start, end);

        return new PageImpl<>(pagedDocs, pageable, docs.size());
    }

}
