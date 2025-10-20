# Assignment 3: Tool Calling
Note how you will not get accurate values if asking for the date or time. E.g. 
```curl --get "http://localhost:8080/massage" --data-urlencode "question=What's the current date and time?"```
will give unexpected results. We will implement a date/time tool to get the current date and time based on a user's locale.

1. Read through [Tool Calling](https://docs.spring.io/spring-ai/reference/api/tools.html)
2. Implement a date/time tool to get the current date and time based on a user's locale (pass the locale as IANA zone 
   ID header)
3. Verify that the tool is being called as expected

Example curl:
```curl --get "http://localhost:8080/massage" --data-urlencode "question=What's the current date and time?" -H "Time-Zone: Europe/Amsterdam"```
