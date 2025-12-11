# Repository Guidelines

> Additional execution constraints:
>
> 1) Before processing the request, translate the language I send into English for comprehension. Prioritize searching the English-language internet, then the Chinese-language internet. The final aggregated results must be delivered in Chinese.
> 2) When modifying files, use the apply_patch tool.
> 3) Always write source and resource files as UTF-8 without BOM; do not rely on OS locale or system code pages. Avoid introducing BOMs; keep ASCII unless non-ASCII is required.

## Project Structure & Module Organization

- Root contains three independent Spring Boot samples: `jdk8_springboot2`, `jdk17_springboot3`, and `jdk25_springboot4`. Pick the module matching the Java/Spring Boot version you need.
- Each module uses the standard layout: `src/main/java` for code, `src/main/resources` for configuration and `schema.sql`, `src/test/java` and `src/test/resources` for tests and fixtures.
- Maven (`pom.xml`) is the primary build; `build.gradle` is provided for Gradle users but no wrapper scripts are checked in, so rely on a local Gradle only if needed.

## Build, Test, and Development Commands

- Full verify (build + unit/integration tests): `cd jdk17_springboot3 && mvn clean verify` (swap module folder as needed).
- Run the app locally: `mvn spring-boot:run -Dspring-boot.run.profiles=local` from the chosen module.
- Generate jOOQ classes from `src/main/resources/schema.sql`: `mvn -Pcodegen generate-sources` (outputs to `target/generated-sources/jooq`; add the directory to your IDE’s sources).
- Package without tests when iterating: `mvn package -DskipTests`.

## Coding Style & Naming Conventions

- Java code uses 4-space indentation, braces on the same line, and organized imports; keep Spring stereotypes (`@Service`, `@Repository`, `@Configuration`) at the class level.
- Packages stay under `com.example...` per module; classes are PascalCase, methods/fields are camelCase. Tests end with `Tests`.
- Configuration lives in `src/main/resources`; keep secrets out of the repo and prefer environment variables or profiles for overrides.

## Testing Guidelines

- Spring Boot’s `spring-boot-starter-test` provides JUnit Jupiter; prefer `@SpringBootTest` or slice tests (`@DataJpaTest`) instead of ad-hoc context wiring.
- Name test classes after the unit under test with a `Tests` suffix and use descriptive method names (`methodUnderTest_shouldBehavior`).
- Aim to cover new branches and database interactions; keep assertions focused and avoid shared mutable state between tests.
- Quick cycle: `mvn test`; targeted class: `mvn -Dtest=MyServiceTests test`.

## Commit & Pull Request Guidelines

- Commit messages should be imperative and scoped (`Add jOOQ codegen profile`, `Fix Postgres transaction test`); keep the subject under ~72 characters.
- PRs should describe the change, how to run/verify it, and note any database/profile requirements. Link issues where applicable and include screenshots or logs for behavior changes.
- Keep PRs module-scoped when possible to simplify review; call out cross-module impacts explicitly.

## Database & Codegen Tips

- The optional `codegen` Maven profile reads `schema.sql` via jOOQ’s DDLDatabase; keep the schema current with your migrations or test fixtures.
- Do not commit generated sources; verify the generated package remains `com.example.tx.jooq.generated` unless you intentionally refactor it.
