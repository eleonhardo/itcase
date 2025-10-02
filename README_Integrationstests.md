# 🧪 Integrationstests mit Spring Boot und Testcontainers

Dieses Projekt zeigt, wie Integrationstests mit **Spring Boot**, **Testcontainers** (für MongoDB) und einem gemeinsamen **Spring-Kontext** effizient gestaltet werden können.

---

## ✅ Ziel

- **Einmaliger ApplicationContext** für alle Integrationstests (Performance)
- Nutzung von **Testcontainers** für eine echte Datenbankumgebung (MongoDB)
- Optional: Nutzung von `@MockBean` für isolierte Tests mit separatem Kontext

---

## 📦 Projektstruktur

```
src/test/java
├── com.example.itcase
│   ├── AbstractIntegrationTest.java      // Gemeinsame Basisklasse
│   ├── DbInitializer.java                // Startet MongoDB Testcontainer
│
├── com.example.itcase.tests1
│   ├── UserRepositoryITCase.java         // echter Test, teilt Context
│   ├── UserRepositoryITCase2.java        // verwendet @MockBean → eigener Context
│
├── com.example.itcase.tests2
│   ├── UserRepositoryITCase3.java        // echter Test, teilt Context (trotz anderem Package)
```

---

## 🧠 Spring-Kontext-Wiederverwendung (Context Caching)

Spring nutzt einen **Kontext-Cache**, um den ApplicationContext zwischen Tests wiederzuverwenden – **wenn die Konfiguration identisch ist**:

### Kontext wird **geteilt**, wenn:
- `@SpringBootTest(classes = ItcaseApplication.class)` identisch
- `@ActiveProfiles` gleich
- `@ContextConfiguration` identisch
- **keine** `@MockBean` oder `@MockitoBean` verwendet wird
- Tests in beliebigen Packages (wenn `@SpringBootTest(classes = …)` explizit ist)

### Kontext wird **nicht geteilt**, wenn:
- `@MockBean` oder `@MockitoBean` verwendet werden (z. B. `UserRepositoryITCase2`)
- Properties/Beans sich unterscheiden
- andere Initializer verwendet werden

---

## 🧪 Beispiel: Kontext-Hash prüfen

In der `AbstractIntegrationTest`:

```java
@BeforeAll
void printContextHash() {
    LOG.info(">>> {}: ApplicationContext hash: {}", getClass(), context.hashCode());
}
```
In `AbstractIntegrationTest` könnte man auch @MockBean bean reinlegen wie Virenscanner, die vermutlich immer mocked werden sollen
📋 Ausgabe im Test-Log zeigt, ob ein gemeinsamer Kontext verwendet wurde.

---

## 📌 Empfehlung

| Typ                   | Empfehlung                      |
|------------------------|----------------------------------|
| "Echte" Integrationstests | `@SpringBootTest`, reale DB, kein MockBean |
| Unit-Tests mit Mocks     | `@ExtendWith(MockitoExtension.class)` – kein Spring-Kontext notwendig |
| Performance-Tipp         | Kontext-Wiederverwendung testen mit Logging oder Spring Cache Analyzer |

---

## 🔧 Nützlich

Aktiviere Spring-Kontext-Cache-Logging mit:

```properties
spring.test.context.cache.logging.enabled=true
```

Ergebnis in der Konsole:
```
Spring test ApplicationContext cache statistics:
    Size = 1, Hit count = 4, Miss count = 1
```

---

© 2025 – Integrationstests mit Spring Boot, MongoDB, Testcontainers