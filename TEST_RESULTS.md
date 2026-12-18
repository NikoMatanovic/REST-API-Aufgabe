# Verified test results

Executed using OpenJDK 25.0.2, Maven 3.9.12 and Spring Boot 4.2.0. Command: `mvn clean test` (offline after fetching dependencies).

**BUILD SUCCESS – 72 tests run, 0 failures, 0 errors, 0 skipped.**

| Test suite | Tests | Failures | Errors | Skipped |
|---|---:|---:|---:|---:|
| ExerciseApplicationTest | 1 | 0 | 0 | 0 |
| PostalAddressTest | 2 | 0 | 0 | 0 |
| RichTypesTest | 38 | 0 | 0 | 0 |
| StudentEnumsTest | 2 | 0 | 0 | 0 |
| StudentIdTest | 3 | 0 | 0 | 0 |
| StudentNoteTest | 2 | 0 | 0 | 0 |
| StudentTest | 5 | 0 | 0 | 0 |
| CreateStudentCommandTest | 2 | 0 | 0 | 0 |
| InMemoryStudentServiceTest | 6 | 0 | 0 | 0 |
| StudentMapperTest | 3 | 0 | 0 | 0 |
| CreateStudentRequestTest | 8 | 0 | 0 | 0 |

## JaCoCo coverage

| Metric | Covered | Missed | Coverage |
|---|---:|---:|---:|
| Instruction | 1010 | 0 | 100.0% |
| Branch | 26 | 0 | 100.0% |
| Line | 194 | 0 | 100.0% |
| Complexity | 80 | 0 | 100.0% |
| Method | 67 | 0 | 100.0% |
| Class | 30 | 0 | 100.0% |

Coverage is for the current starter's analyzed bytecode (including normal JaCoCo filters); it does not mean every possible behavior has been tested. StudentResource and its web-layer tests are intentionally absent. Re-run the tests to generate the interactive HTML report at `target/site/jacoco/index.html`.
