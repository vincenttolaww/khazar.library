# Task 8 - Khazar Library Manager

Bu repository-də ilk hazırladığımız Spring Boot kitabxana meneceri layihəsidir.

Əsas tətbiq qəsdən repository-nin kökündə saxlanılır ki, Gradle və Docker quruluşu birbaşa işləsin. Layihəyə aid əsas hissələr:

- REST API: `/api/books`
- `@Valid` validasiyası və vahid JSON xəta formatı
- 404 olmayan kitab, 409 təkrar ISBN xətaları
- Thymeleaf kitab siyahısı, detal və əlavə etmə forması
- CSS, logo, header/footer fragment-ləri
- PostgreSQL Docker Compose və Dockerfile
- `ANSWERS.md`

Əsas tətbiq faylları repository kökündəki `src/`, `build.gradle`, `Dockerfile` və `docker-compose.yml` fayllarıdır.
