# Assignment 1
We will first set up our chat client:
1. Read through the resources below
2. Use Ollama's `mistral` model to set up a `ChatClient` using Ollama's local server.
3. Create a `MassageBookingController` and `MassageBookingService` to handle booking requests, using the ChatClient bean 
   in the booking service. Start with a simple `GET` endpoint with a `question` parameter.
4. Curl the endpoint with a random question to test it out, e.g. ```curl --get "http://localhost:8080/massage"
   --data-urlencode "question=Can I book a massage?"``` (you should get a response from the model, but nothing yet about
   actual massage booking)

### Resources

- [Chat Client API](https://docs.spring.io/spring-ai/reference/api/chatclient.html)
- [Ollama Chat](https://docs.spring.io/spring-ai/reference/api/chat/ollama-chat.html)
- Optional to read, but interesting: [Chat Models Comparison](https://docs.spring.io/spring-ai/reference/api/chat/comparison.html)
