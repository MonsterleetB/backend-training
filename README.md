# backend-training

This is a personal backend training project to display my basic backend abilities

It's a small API that handles users, each user has the following :
- a username
- a country
- a birthdate

Optionally, they can have the following :
- a gender (set to UNSPECIFIED if empty)
- a phone number

Users can be registered and found using their username.
Users must be 18 or older and live in France to succesfully register.
Users are stored in a H2 database stored entirely in memory, so it's emptied after the server closes.

# How to launch

You must have Java 25 and Maven to launch the project.

After cloning, first execute this command to launch the server:

```
mvn spring-boot:run
```

And voilà! You can now send API requests!

# API Paths

For the API, you can request `http://localhost:8080/` directly

Here are the available paths:

Get every user, returns list of json users 

GET `http://localhost:8080/`

Get specific user, returns user or 404 error if user doesn't exist

GET `http://localhost:8080/?username=...`

Register a new user using json body, returns 201 Created if everything went well

POST `http://localhost:8080/`

example json :
```json
{
    "username": "Pierre",
    "birthdate": "1999-01-01",
    "country": "France",
    "gender": "MAN",
    "phoneNumber": "06 07 88 56 45"
}
```

If you want to test requests quickly, there is a Postman collection in the repo you can import