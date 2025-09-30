package souradippatra.Spring_Lucene_Search_Engine.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import souradippatra.Spring_Lucene_Search_Engine.entity.DocumentEntity;

public interface DocumentRepository extends JpaRepository<DocumentEntity, Long> {
}
