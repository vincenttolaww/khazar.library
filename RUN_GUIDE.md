# Task Showcase - UI və kod nümayişi

## 1. Launcher-i açmaq

Repository qovluğunda `OPEN_TASKS.cmd` faylına iki dəfə klik edin. Açılan launcher-də hər HTML taskının UI-si və GitHub-dakı kod keçidi var.

## 2. Kodu IntelliJ IDEA-da açmaq

IntelliJ IDEA → **Open** → repository kök qovluğunu seçin:

`C:\Users\Nuray\Downloads\demo\demo`

Java taskları `tasks/` qovluğundadır. Task 8-in Spring Boot kodu isə `src/` qovluğundadır.

## 3. Kodu VS Code-da açmaq

CMD-də:

```cmd
cd /d C:\Users\Nuray\Downloads\demo\demo
code .
```

## 4. Task 8-i işlətmək

```cmd
cd /d C:\Users\Nuray\Downloads\demo\demo
docker compose up --build
```

Sonra `http://localhost:8080/books` ünvanını açın. REST API `http://localhost:8080/api/books` ünvanındadır.

## 5. Müəllimə göstərmə ardıcıllığı

1. `index.html` launcher-i açın.
2. Task 1–4 üçün **UI-ni aç** düymələrini göstərin.
3. Hər taskın **Koda bax** linki ilə HTML/CSS kodunu göstərin.
4. Task 5–7 üçün GitHub-dakı Java source fayllarını və terminal nəticəsini göstərin.
5. Task 8 üçün əvvəl `src/` kodunu, sonra Docker ilə işləyən `/books` səhifəsini və `/api/books` JSON cavabını göstərin.
