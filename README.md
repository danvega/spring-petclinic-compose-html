# Spring PetClinic — Compose HTML Edition

[![Spring Software Factory CI](https://github.com/danvega/spring-petclinic-compose-html/actions/workflows/gradle-build.yml/badge.svg)](https://github.com/danvega/spring-petclinic-compose-html/actions/workflows/gradle-build.yml)

A modernized rewrite of [Spring PetClinic](https://github.com/spring-projects/spring-petclinic) replacing Thymeleaf, Bootstrap, and FontAwesome with server-side **Compose HTML** views and a typed CSS design system—while keeping the entire backend (Spring MVC controllers, JPA entities, repositories, validation, i18n, and tests) in **Java**.

Inspired by Sébastien Deleuze's Spring blog post: [Fullstack rendering with Spring and Compose HTML](https://spring.io/blog/2026/12/08/fullstack-rendering-with-spring-and-compose-html) and [sdeleuze/spring-compose-html](https://github.com/sdeleuze/spring-compose-html).

![Spring PetClinic home page with owner search, live clinic totals and the five most recently registered owners](assets/home-screenshot.png)

[Owner directory](assets/owners.png) · [Pets and visits](assets/pets-and-visits.png) · [Veterinarians](assets/veterinarians.png) · [Mobile home page](assets/mobile.png)

## Why This Exists

You don't need to rewrite a Java Spring Boot app in Kotlin to take advantage of Compose HTML for fast, type-safe, compile-time-checked server-side rendering:

- **Java stays Java:** All Spring MVC `@Controller`s, Spring Data JPA repositories, entities, Bean Validation, and tests remain standard Java.
- **Kotlin is just the view layer:** `@Composable` HTML pages and a typed `StyleSheet` live in `src/main/kotlin/.../view/` and return a standard Spring MVC `View` callable directly from Java controllers:

```java
@GetMapping("/owners/{ownerId}")
public ModelAndView showOwner(@PathVariable("ownerId") int ownerId, Model model) {
    Owner owner = this.owners.findById(ownerId)
        .orElseThrow(() -> new IllegalArgumentException("Owner not found with id: " + ownerId));
    String message = (String) model.asMap().get("message");
    String error = (String) model.asMap().get("error");
    ModelAndView mav = new ModelAndView(
        OwnerPages.ownerDetailsView(owner, message, error, Messages.forCurrentLocale(this.messageSource)));
    mav.addObject(owner);
    return mav;
}
```

## Highlights

- **Zero Thymeleaf / Zero WebJars:** No runtime template parsing, no expression language evaluation, and no Bootstrap or FontAwesome dependencies.
- **Typed CSS Design System:** All styling is authored in Kotlin via Compose HTML's `StyleSheet` (`PetClinicStyles.kt`) with responsive layouts, warm botanical palette, and clean typography.
- **Full PetClinic Feature Parity:**
  - Live clinic totals, owner search and quick access to the five newest owners
  - Searchable, paginated Owners directory with avatar badges and pet pills
  - Owner detail profiles with Pet cards and visit histories
  - Create/Edit Owner, Create/Edit Pet, and Book Visit flows with Bean Validation & inline error messages
  - Paginated Veterinarians directory + `/vets` JSON/XML API
  - Spring `MessageSource` translations with a header menu for all ten supported languages
  - Custom Compose HTML error page wired via Spring Boot's `ErrorViewResolver`
- **Fast Hot Reload:** Spring Boot DevTools restarts the app in sub-second time when Kotlin views or Java controllers change.

## Project Layout

```text
src/main/
├── java/org/springframework/samples/petclinic/
│   ├── owner/      # Owner, Pet, Visit entities, repositories, validators, MVC controllers
│   ├── vet/        # Vet, Specialty entities, repository, MVC & JSON/XML controller
│   └── system/     # WelcomeController, CrashController, WebConfiguration (i18n + ErrorViewResolver)
└── kotlin/org/springframework/
    ├── experimental/compose/servlet/  # Spring MVC ComposeHtmlView integration
    └── samples/petclinic/view/
        ├── PetClinicStyles.kt         # Typed Compose HTML StyleSheet
        ├── Layout.kt                  # Shared HTML shell, navbar, breadcrumbs, pagination, footer
        ├── Messages.kt                # Spring MessageSource + BindingResult error bridge
        ├── WelcomePage.kt             # Owner search, clinic totals, recent owners
        ├── OwnerPages.kt              # Find owners, owners list, owner profile, owner form
        ├── PetPages.kt                # Pet form and visit booking form
        ├── VetPages.kt                # Veterinarians directory
        └── ErrorPages.kt              # Custom HTTP error page
```

## Running Locally

Requires **JDK 17+**.

```bash
./gradlew bootRun
```

Then open <http://localhost:8080/> (use `./gradlew bootRun --args='--server.port=8081'` if port `8080` is busy).

For hot reload while editing views or controllers, run continuous compilation in a second terminal:

```bash
./gradlew -t classes
```

### Check the UI by hand

Start with a fresh run using the default in-memory H2 database. Restarting the app resets the sample data.

1. On **Home**, look for 10 owners, 13 pets and 6 veterinarians. The five newest owners appear below the search box.
2. Search for `Davis`. Both Betty and Harold should appear. Search for `Coleman` to open Jean’s record directly.
3. Under **Samantha**, choose **Add Visit**. Enter a description and clear the date. The form should block submission. Choose tomorrow and submit again. The visit should appear once, marked **Upcoming**.
4. Open **Add Owner**. Enter a name and a two-digit telephone number. Submit and check that your name stays in the form and the telephone error appears beside the field.
5. Open **Owners**, go to page 2 and switch languages using the globe. The directory should stay on page 2. Narrow the browser to phone width and open an owner from the stacked list.

## Running Tests & Quality Gates

```bash
./gradlew check
```

Every build and pull request runs through the **Spring Software Factory** pipeline ([gradle-build.yml](.github/workflows/gradle-build.yml)):

- **Multi-LTS JDK Verification:** Compiles and tests on both **Java 17** and **Java 21**.
- **Strict HTML5 Validation:** Sets `COMPOSE_HTML_VALIDATE_STRICTLY=true` during test execution so Compose HTML validates every rendered tag, nesting rule, and attribute.
- **Code Quality & Formatting:** Enforces Spring JavaFormat (`checkFormat`), `nohttp` Checkstyle rules, Kotlin `-Xjsr305=strict` null-safety interop, and Java deprecation/unchecked compiler warnings.
- **Full-Stack & Security Tests:** Runs MockMvc controller slices, end-to-end owner/pet/visit CRUD journeys, XSS escaping checks, i18n sync & localization tests, concurrency tests, and custom error page integration tests.
- **Coverage Gate:** Generates JaCoCo reports and enforces a minimum 75% line coverage threshold across application code.
- **Executable JAR Smoke Test:** Packages the real `bootJar`, boots it in CI, and verifies `/actuator/health`, HTML routes, `/vets` JSON API, and HTTP 500 error rendering live.
- **Dependency Hygiene:** Weekly automated Gradle and GitHub Actions updates via Dependabot.

To auto-format Java sources locally:

```bash
./gradlew format
```

## Credits & License

- Based on [spring-projects/spring-petclinic](https://github.com/spring-projects/spring-petclinic) (Apache 2.0 License)
- Compose HTML Spring MVC integration from [sdeleuze/spring-compose-html](https://github.com/sdeleuze/spring-compose-html) (Apache 2.0 License)
- Built with [JetBrains Compose HTML EAP](https://github.com/JetBrains/compose-multiplatform/tree/master/html/eap) and Spring Boot 4.2
