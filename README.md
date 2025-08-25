
# Spring Boot WebFlux — RapidAPI Real-Time News (Full Story Coverage)

This app exposes a local API that proxies **RapidAPI — Real-Time News Data** endpoint: `GET /full-story-coverage`.

## Requirements
- Java 17+
- Maven 3.9+
- A RapidAPI key for the "Real-Time News Data" API

## Configure
Set your key via env var:
```bash
# Windows (PowerShell)
setx RAPIDAPI_KEY "your_key_here"

# macOS/Linux (bash)
export RAPIDAPI_KEY=your_key_here
```

Or set it in `src/main/resources/application.yml` under `rapidapi.key`.

## Run
```bash
mvn spring-boot:run
```

## Endpoints

- Raw passthrough of RapidAPI JSON:
```
GET http://localhost:8080/api/news/full-story/raw?story=<STORY_ID>&sort=RELEVANCE&country=US&lang=en
```

- Mapped list of `top_news` articles:
```
GET http://localhost:8080/api/news/full-story?story=<STORY_ID>&sort=RELEVANCE&country=US&lang=en
```

Both endpoints forward the headers:
- `X-RapidAPI-Host: real-time-news-data.p.rapidapi.com`
- `X-RapidAPI-Key: <from config>`
