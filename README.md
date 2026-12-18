# Students – StudentResource practice

A self-contained Maven starter for the T1 exercise in `exercise.pdf`, reconstructed from the PDF's model. As in Change, the layers and their supporting tests are ready, but **implementing and testing StudentResource is your exercise**. This starter is not the school's original source.

## 1. Start the project

Requirements: **JDK 25** and an internet connection for the first Maven build. Spring Boot **4.2.0** is configured. No Docker, database, or JPA setup is necessary.

1. Extract the ZIP, then open the `student-resource-practice` folder in IntelliJ IDEA.
2. Select JDK 25 in Project Structure and set the Maven importer/runner to that JDK, if necessary.
3. Import the `pom.xml` as a Maven project.
4. In the project's terminal:

```bash
./mvnw clean test
./mvnw spring-boot:run
```

On Windows use `mvnw.cmd` instead. If extraction removed execute permissions on Linux, run `chmod +x mvnw`. With Maven already installed, `mvn clean test` works too. Before you write the resource, the application starts but `/students` has no route and returns 404.

The JaCoCo test coverage report is generated at `target/site/jacoco/index.html`. Open it in your browser after running tests.

## 2. Architecture

All sources use the base package `net.iqconsultancy.exercise`.

```text
common/
  Guard, SingleValue, EntityId, CodedEnum
  refs/StudentRef
  valueobjects/PostalAddress and its rich types
students/
  domain/   Student, StudentNote, their TSID ids, enums and rich types
  service/  StudentPort, CreateStudentCommand, InMemoryStudentService
  web/
    StudentMapper
    dto/    validated request records and response records
    [StudentResource.java — create this yourself]
```

Request flow once your controller exists:

```text
JSON -> CreateStudentRequest (@Valid)
     -> StudentMapper.toCommand(request)
     -> StudentPort
     -> InMemoryStudentService
     -> Student (domain)
     -> StudentMapper.toResponse(student)
     -> StudentResponse -> JSON
```

- **Domain**: Rich types validate their invariants even without HTTP. Student is a non-JPA aggregate; it owns an ordered list of notes. TSID is the internal ID, while StudentRef is the natural key for lookup.
- **Service**: The port is the interface your resource depends on. A temporary service implements it with an in-memory map, so you can actually try your REST API without persistence.
- **Web**: The request DTO uses Bean Validation. The mapper translates primitive JSON-friendly values into rich types, and converts the domain into response DTOs.
- **Tests**: Unit tests cover rich-type boundaries, null and blank inputs, IDs, address and notes, aggregate invariants, enums, commands, service, DTO validation (including nested addresses), and mapping. A context test checks that Spring provides the StudentPort bean.

## 3. Your task — implement StudentResource

Create `src/main/java/net/iqconsultancy/exercise/students/web/StudentResource.java`.
Use constructor injection of **StudentPort**, not InMemoryStudentService or a repository.
The base URI is `/students`, without any extra prefix.

The interface is:

```java
List<Student> findAll();
Optional<Student> findByRef(StudentRef ref);
Student create(CreateStudentCommand command);
```

| Endpoint | Port operation | Expected HTTP response |
| --- | --- | --- |
| GET /students | findAll() | 200 OK, an array of StudentResponse objects (empty array if no students) |
| GET /students/{ref} | findByRef(new StudentRef(ref)) | 200 OK with StudentResponse; 404 if Optional is empty |
| POST /students | create(StudentMapper.toCommand(request)) | 201 Created, Location pointing to /students/{ref}; return StudentResponse as body |

Hints, not the implementation:
- Use Spring MVC annotations, `ResponseEntity`, and the provided `StudentMapper`.
- GET by ref takes the natural key as a string, not a TSID. Convert it to StudentRef when passing it to the port.
- Use `@Valid @RequestBody` for CreateStudentRequest so invalid JSON input returns 400.
- For POST, construct the Location from the **created** student's ref; consider safe URI segment encoding.
- No repository, JPA, Testcontainers or HATEOAS is required for this exercise.

### Example POST body

```json
{
  "ref": "STU-001",
  "firstName": "Anna",
  "lastName": "Muster",
  "email": "anna@example.com",
  "company": "Example GmbH",
  "phone": "+43 1234567",
  "homeAddress": {
    "street": "Hauptstraße",
    "houseNumber": "12A",
    "postalCode": "1010",
    "city": "Vienna",
    "countryCode": "AT"
  },
  "registeredOn": "2026-09-01"
}
```

After implementing the resource, send this via IntelliJ's HTTP Client (use `requests.http`) or curl. Repeat the GET requests to see the created student.

## 4. Your next task — StudentResourceTest

Create `src/test/java/net/iqconsultancy/exercise/students/web/StudentResourceTest.java`. Spring Boot 4's MVC test support is already in the POM.

Start with these imports and annotations (no controller-test solutions are provided):

```java
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
```

Use `@WebMvcTest(StudentResource.class)`, inject `MockMvc`, and declare a `@MockitoBean StudentPort` so you can use Mockito stubbing and verify calls. Test fixtures can be reused from `StudentFixtures`.

| Test case | Expected result | Verify |
| --- | --- | --- |
| list with students | 200, JSON array with correct ref(s) | findAll called |
| empty list | 200, [] | findAll called |
| known ref | 200, correct response DTO | findByRef called with StudentRef |
| unknown ref | 404 | findByRef called with StudentRef |
| valid POST | 201, Location header ends in /students/STU-001, response field values | create called with the mapped command |
| missing firstName | 400 | create never called |
| invalid email | 400 | create never called |
| invalid nested homeAddress | 400 | create never called |
| missing homeAddress | 400 | create never called |

Use `when(...).thenReturn(...)`, `mockMvc.perform(...)`, `andExpect(...)`, and `verify(...)`. For POST use `contentType(MediaType.APPLICATION_JSON)` and valid JSON matching the request DTO.

## 5. Design decisions (not specified by the PDF)

- The PDF describes a model and supplied interfaces, not the actual Java code or port signatures. The signatures here are intentionally simple and can be adapted if your school provides the original starter later.
- Required strings cannot be blank; optional strings/addresses may be null. Non-null optional text must not be blank.
- Country code is a two-letter uppercase string (e.g. AT); no actual-country registry lookup is performed. Email format has basic domain-level validation and standard Bean Validation on the DTO.
- Create accepts registration date explicitly, defaults status to ACTIVE and active to true, generates a TSID, and starts with no notes. There is no separate note-management endpoint.
- JSON responses expose enum names such as ACTIVE, not the internal codes (A, I, etc.). They also expose a TSID as a string rather than a nested value object.
- The in-memory implementation honors ref and email uniqueness (email comparison is case-insensitive). It is only for local practice and data is lost on restart. The exercise only specifies 404 and 201 for these routes; mapping DuplicateStudentException to HTTP 409 and malformed refs to HTTP 400 are optional extensions to your resource/advice.
- Constructor calls and records are explicitly written instead of Lombok, so the model is easy to inspect and has no annotation-processing dependency.
