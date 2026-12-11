Tool: Kimi K3.1 Pro (OpenCode)
Date: 2026-12-09
Prompt: docs/ai/l4-prompt.txt

## 1. Black-box test cases

### `requiresRating`

| id | method | input | expected result | equivalence partition or boundary value covered |
|---|---|---|---|---|
| TC-01 | requiresRating | `releaseDate = 1968-10-31` | `false` | RP1; BV: the day immediately before MPAA_START |
| TC-02 | requiresRating | `releaseDate = 1968-11-01` | `true` | RP2; BV: exactly MPAA_START |
| TC-03 | requiresRating | `releaseDate = 1997-12-20` | `true` | RP2; representative value well after the boundary |
| TC-04 | requiresRating | `releaseDate = null` | throws `NullPointerException` | RP3: null release date |

### `isAllowed`

| id | method | input | expected result | equivalence partition or boundary value covered |
|---|---|---|---|---|
| TC-05 | isAllowed | `releaseDate = 1968-10-31`, `rating = null` | `true` | DP1 × RT1; BV: day before MPAA_START |
| TC-06 | isAllowed | `releaseDate = 1968-10-31`, `rating = Rating.G` | `true` | DP1 × RT2; rating is present |
| TC-07 | isAllowed | `releaseDate = 1968-11-01`, `rating = null` | **Not decided by the written contract** | DP2 × RT1; BV: exactly MPAA_START |
| TC-08 | isAllowed | `releaseDate = 1968-11-01`, `rating = Rating.PG` | `true` | DP2 × RT2; BV: exactly MPAA_START |
| TC-09 | isAllowed | `releaseDate = 1997-12-20`, `rating = null` | **Not decided by the written contract** | DP2 × RT1; representative value inside the on/after partition |
| TC-10 | isAllowed | `releaseDate = null`, `rating = null` | throws `NullPointerException` | DP3 × RT1 |
| TC-11 | isAllowed | `releaseDate = null`, `rating = Rating.R` | throws `NullPointerException` | DP3 × RT2 |

## 2. Equivalence partitions and boundary values

### Partitions for `requiresRating`

- **RP1:** Non-null release dates before 1968-11-01; the contract promises `false`.
- **RP2:** Non-null release dates on or after 1968-11-01; the contract promises `true`.
- **RP3:** A null release date; the contract promises `NullPointerException`.

**Boundary values used:**

- 1968-10-31, immediately before the boundary.
- 1968-11-01, the boundary itself.
- 1997-12-20 is only a representative value inside RP2, not a boundary value.

### Partitions for `isAllowed`

Release-date partitions:

- **DP1:** Non-null release dates before 1968-11-01.
- **DP2:** Non-null release dates on or after 1968-11-01.
- **DP3:** A null release date.

Rating partitions:

- **RT1:** `rating = null`, meaning that the movie has no rating.
- **RT2:** A non-null `Rating` value, meaning that a rating is present.

The six combinations are DP1 × RT1, DP1 × RT2, DP2 × RT1, DP2 × RT2, DP3 × RT1, and DP3 × RT2.

**Boundary values used:**

- 1968-10-31, immediately before MPAA_START.
- 1968-11-01, exactly MPAA_START.
- 1997-12-20 is a representative value in DP2, not a boundary value.

## 3. Cases not decided by the contract and assumptions made

### Cases not decided

1. For `isAllowed`, when `releaseDate` is on or after 1968-11-01 and `rating` is null, the written `@return` does not explicitly state the result. It states when the result is true, but does not explicitly say “otherwise false” or “if and only if.” TC-07 and TC-09 therefore remain undecided rather than assuming `false`.
2. The contract specifies the exception type for a null `releaseDate`, but does not specify the exception message. No particular message should therefore be expected.
3. The contract does not assign different results to different non-null enum values such as `G`, `PG`, or `R`. It provides no basis for separate expectations for individual rating labels.

### Assumptions made

1. “Rating is present” is interpreted as `rating != null`, following the `@param rating` description.
2. `Rating.G`, `Rating.PG`, and `Rating.R` are used as representatives of RT2. No assumption is made that one non-null rating has different behavior from another.
3. “Before,” “on,” and “after” are interpreted as comparisons between calendar dates represented by `LocalDate`, without introducing times or zones.
4. The release-year-1930 rule is not included in these cases because the class contract explicitly assigns that rule to `Movie`.
5. No assumption is made that the undecided cases in TC-07 and TC-09 should return `false`; the contract would need to state that explicitly.
