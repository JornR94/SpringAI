# Assignment 4: RAG using Vector Store
It's time to actually start building our long-awaited Knead for Speed application! For the chat bot to be aware of
massage salons, we need to add a way for the LLM model to receive up-to-date information about salons. We can implement
this using RAG and a vector store.

1. Add PGvector VectorStore to the application. 
2. Create a locally running PostgreSQL database that supports embeddings, for our `VectorStore`.
3. Set up the application so that it can connect to the locally running PostgreSQL database (tip: set `initialize-schema`
   to true for schema initialization).
4. Initially, add some test records to the VectorStore, so we can test whether our chat bot can use the VectorStore
   records as needed. When you can query the MassageBookingService and get results based on VectorStore records, move
   on to assignment 5.

### Resources
- [Vector Databases](https://docs.spring.io/spring-ai/reference/api/vectordbs.html)
- [PGvector Vector Database](https://docs.spring.io/spring-ai/reference/api/vectordbs/pgvector.html)
- [Retrieval Augmented Generation](https://docs.spring.io/spring-ai/reference/api/retrieval-augmented-generation.html)
- [Video from Josh Long building a demo app](https://youtu.be/ZLvVeKxKVyI?si=BDZFBrvyngjXqQDn&t=576) (start time set for 
  RAG specific stuff)
- [Ollama Embeddings in Spring AI](https://docs.spring.io/spring-ai/reference/api/embeddings/ollama-embeddings.html)
  - More info on [Ollama Embedding models](https://ollama.com/blog/embedding-models)

### Solution
1. Add local database:
```bash
docker run -it --rm \
  --name postgres \
  -p 5432:5432 \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  ankane/pgvector

```

2. Add VectorStore with dummy data to `MessageBookingService`
3. Update `application.yml` with vector store and database configuration
4. Then run something like
```curl --get "http://localhost:8080/massage" --data-urlencode "question=With whom can I get a foot massage?" -H "Time-Zone: Europe/Amsterdam"```
