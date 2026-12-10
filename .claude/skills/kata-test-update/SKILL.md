---
name: kata-test-update
description: Update or add tests for a Codewars-style kata in this repo (src/test/java/code/wars/<kata_package>/). Use when asked to update, improve, rewrite, extend or add tests for a kata, or to make a kata test follow project conventions. Never changes production code under src/main.
---

# Kata test update

Update the tests of one kata so they read like the rest of the project. Only files under `src/test/java` change.

## Hard rules

- **Never touch production code.** Do not edit anything under `src/main/java`, even to fix a missing import or a compile error. If production code blocks compilation, say so in the final report and stop short of changing it.
- Only edit the kata's test file (`<KataName>Test.java`, or the `KataTest.java` used in that package). Create a new test file only if the kata has none.
- Keep the existing package, class name and the sample cases the kata author supplied. Do not delete a test unless it duplicates another one.

## Steps

1. **Read the kata's description and production code.** Use the task text from the user, the kata's comments and the production class to learn the real contract (inputs, outputs, ordering rules, error cases). Do not guess the contract from the existing test expectations alone.
2. **Read the test file and one or two reference tests** from `src/test/java/code/wars/the_train_driver/KataTest.java` and `src/test/java/code/wars/kingdoms/jousting/KataTest.java`.
3. **Plan the cases.** List the sample cases already in the file, then the obvious edge cases (see below). Skip anything the contract does not define.
4. **Rewrite the file** following the conventions below.
5. **Verify** with the project's Gradle wrapper, scoped to the kata package: `./gradlew test --tests 'code.wars.<kata_package>.*'`. Report the real result. If the production code is still a stub, tests will fail. That is expected; say so and do not fix production code.

## Conventions

### Test names

Use `should_<result>_when_<condition>` with snake_case words, following the pattern:

`should_return_a_when_b_happens_and_c_exists`

- `should_` first, then what the code returns or does.
- `when_` introduces the scenario, with `_and_` joining extra conditions.
- Use plain words joined by underscores. Do not use camelCase inside a name.
- Describe behaviour, not implementation. Good: `should_return_empty_array_when_no_bodies_exist`. Bad: `test1`, `testEmpty`, `annotateWorks`.

### Structure

Every test body has three labelled blocks, in this order:

```java
@Test
void should_return_a_when_b_happens_and_c_exists() {
    // given
    ...

    // when
    ...

    // then
    assertThat(result).isEqualTo(...);
}
```

Keep `// given`, `// when` and `// then` even for one-line setups. Use one `// when` call per test.

### Assertions

- Use AssertJ: `import static org.assertj.core.api.Assertions.assertThat;`. Prefer `isEqualTo`, `containsExactly`, `isEmpty`, `isNegative`, `isPositive`, `isZero`, and `isEqualTo` on arrays.
- Use the JUnit `@Test` annotation from `org.junit.jupiter.api.Test`.
- Use `@ParameterizedTest` with `@MethodSource` when several cases share one assertion shape and the inputs are data, as in `kingdoms/jousting/KataTest.java`. Keep single scenarios as plain `@Test`s.

### Readability: display names and nesting

- Add `@DisplayName` only when the method name cannot carry the meaning, for example for a long sample case that the author named. Do not add a `@DisplayName` to every test.
- Use `@Nested` classes only when there are three or more related tests in one group, such as positive cases, edge cases, or one scenario family, as in `the_train_driver/KataTest.java`. Do not nest a kata with only a handful of flat tests.
- Put shared inputs in a `private static final` constant when the same array appears in several tests, as a sample song or board does.

### Edge cases to add when obvious

Add the edge cases the contract clearly implies, and nothing speculative:

- Empty input (`""`, `[]`, `{}`, empty list or string), when the contract defines it.
- Single element or single character input.
- Null input, only when the production code or the kata text says null is valid or must be handled.
- Boundary values: zero, negative numbers, the smallest and largest value the kata describes.
- Equal values and duplicates, when ordering or comparison is involved.
- Input in the reverse order, or already sorted, when the kata is about ordering.

Do not invent behaviour the kata does not define. If a case is ambiguous, leave it out and mention it in the final report.

### Things to remove

- `System.out.println` and any debug helper.
- Random data (`Collections.shuffle`, `Random`) unless the kata is explicitly about randomness. Use a fixed reversed or rotated input instead, so failures reproduce.
- Commented-out code and `test1`/`test2` names.
- Unused imports.

## Final report

Tell the user:

- which file changed and which tests were added, renamed or removed,
- the Gradle command you ran and its result (passed, or failing tests and why),
- any edge case you left out because the contract did not define it,
- any blocker in production code, which you reported and did not fix.
