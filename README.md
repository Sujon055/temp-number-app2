# Temp Number App (Crash-free, Railway-ready)

This is a minimal Spring Boot app that proxies requests to an SMS provider (sms-activate.org).
It is configured for free hosting platforms like Railway or Render.

## Features
- Reads API key from environment variable `SMS_API_KEY`
- Binds to `PORT` environment variable (Railway/Render)
- Global CORS enabled for `/api/**` (change allowedOrigins in WebConfig for production)
- Connection and read timeouts for upstream calls
- Simple frontend at `/`

## How to deploy on Railway (quick)
1. Create a new GitHub repo and push this project, or upload ZIP.
2. On Railway: New Project -> Deploy from GitHub -> choose this repo.
3. Add Environment Variable:
   - `SMS_API_KEY` = your_api_key_here
4. Deploy and visit the provided HTTPS URL.

## Notes
- Keep your API key secret; do not commit it into source.
- For production, restrict CORS allowedOrigins to your domain.
