# Spring_Lucene_Search_Engine

**A Document Search Engine & Information Retrieval System implemented in Spring Boot and Apache Lucene.**

---

## 🚀 Project Vision
This project demonstrates how to build a **high-performance search engine** on top of **Apache Lucene** with a **Spring Boot** backend.  
It combines:
- **Full-Text Search** (via Lucene)
- **Relational Storage** (via PostgreSQL)
- **REST API** (Spring Boot + Spring Data JPA)
- **Pagination & Sorting** (Spring Data Pageable)

This makes it a compact showcase of **information retrieval systems** for enterprise-grade applications.

---

## ⚙️ Tech Stack
- **Java 21**
- **Spring Boot 3.5.6**
- **Apache Lucene 10.2.1 (LTS)**
- **PostgreSQL**
- **Maven (Jar packaging)**

---
## Running the Application :
    1. Configure PostgreSQL in application.properties:
    > server.port=9595
    > spring.datasource.url=jdbc:postgresql://localhost:5432/lucene_db
    > spring.datasource.username=postgres
    > spring.datasource.password=yourpassword
    > spring.jpa.hibernate.ddl-auto=update

    2. Build & Run:
    > mvn clean package
    > java -jar target/Spring_Lucene_Search_Engine-0.0.1-SNAPSHOT.jar

    3. Server runs on http://localhost:9595
---
## 🎯 Key Highlights :
    - Demonstrates Lucene integration into Spring Boot
    - Shows dual persistence (DB + Search Index)
    - RESTful search API with pagination & sorting
    - Enterprise-ready clean architecture
---
## 🏗️ Future Enhancements :
    - Highlighting search results
    - Advanced analyzers (stemming, stopwords, synonyms)
    - Faceted search
    - Integration with Elasticsearch for distributed scale
---