package souradippatra.Spring_Lucene_Search_Engine.service;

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

    public List<DocumentEntity> search(String query, int limit) throws Exception {
        List<Long> ids = luceneService.searchDocuments(query, limit);
        return repository.findAllById(ids).stream().toList();
    }
}
