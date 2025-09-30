package souradippatra.Spring_Lucene_Search_Engine.config;

import org.apache.lucene.index.DirectoryReader;
import org.apache.lucene.store.Directory;
import org.springframework.boot.actuate.health.Health;
import org.springframework.boot.actuate.health.HealthIndicator;
import org.springframework.stereotype.Component;

@Component
public class LuceneHealthIndicator implements HealthIndicator {

    private final Directory directory;

    public LuceneHealthIndicator(Directory directory) {
        this.directory = directory;
    }

    @Override
    public Health health() {
        try {
            // Try opening the index
            if (DirectoryReader.indexExists(directory)) {
                return Health.up()
                        .withDetail("luceneIndex", "Available")
                        .withDetail("path", directory.toString())
                        .build();
            } else {
                return Health.unknown()
                        .withDetail("luceneIndex", "No index found yet")
                        .withDetail("path", directory.toString())
                        .build();
            }
        } catch (Exception e) {
            return Health.down(e)
                    .withDetail("luceneIndex", "Error accessing index")
                    .build();
        }
    }
}
