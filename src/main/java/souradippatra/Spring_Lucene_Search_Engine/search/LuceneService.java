package souradippatra.Spring_Lucene_Search_Engine.search;

import org.apache.lucene.analysis.Analyzer;
import org.apache.lucene.document.*;
import org.apache.lucene.index.*;
import org.apache.lucene.queryparser.classic.QueryParser;
import org.apache.lucene.search.*;
import org.apache.lucene.store.Directory;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@Service
public class LuceneService {

    private final Directory directory;
    private final Analyzer analyzer;

    public LuceneService(Directory directory, Analyzer analyzer) {
        this.directory = directory;
        this.analyzer = analyzer;
    }

    public void indexDocument(Long id, String title, String content, String author) throws IOException {
        try (IndexWriter writer = new IndexWriter(directory, new IndexWriterConfig(analyzer))) {
            Document doc = new Document();
            doc.add(new StringField("id", String.valueOf(id), Field.Store.YES));
            doc.add(new TextField("title", title, Field.Store.YES));
            doc.add(new TextField("content", content, Field.Store.YES));
            doc.add(new StringField("author", author, Field.Store.YES));
            writer.updateDocument(new Term("id", String.valueOf(id)), doc);
        }
    }

    public List<Long> searchDocuments(String queryStr, int limit) throws Exception {
        List<Long> resultIds = new ArrayList<>();
        try (DirectoryReader reader = DirectoryReader.open(directory)) {
            IndexSearcher searcher = new IndexSearcher(reader);
            Query query = new QueryParser("content", analyzer).parse(queryStr);
            TopDocs topDocs = searcher.search(query, limit);

            for (ScoreDoc scoreDoc : topDocs.scoreDocs) {
                Document doc = searcher.storedFields().document(scoreDoc.doc);
                resultIds.add(Long.valueOf(doc.get("id")));
            }
        }
        return resultIds;
    }
}
