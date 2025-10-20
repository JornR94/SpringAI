# Assignment 2: Chat Memory
Notice that if you call something like ```curl --get "http://localhost:8080/massage" --data-urlencode "question=I live in Rotterdam"```
and you call ```curl --get "http://localhost:8080/massage" --data-urlencode "question=Where do I live?"``` there is no
memory of the previous question. We will add a memory to the chatbot in this assignment.
1. Read through [Chat Memory](https://docs.spring.io/spring-ai/reference/api/chat-memory.html)
2. Add an in-memory repository to the chatbot (challenge with more time: configure memory with `JdbcChatMemoryRepository`)
3. Verify that the memory is working
