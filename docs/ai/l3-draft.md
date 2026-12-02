Tool: <GLM 5.3 >
Date: 2026-11-25
Prompt: docs/ai/l3-prompt.txt


# Spec: Find family-appropriate movies quickly

Source: `docs/intent/movie_filter.md` (the intent.md for this task, status: draft).
Scope: only what the intent asks for. Everything this spec adds on its own is marked and listed in §3 and §4.

## 1. Functional requirements

Every requirement below can be checked by giving the system a known set of movies, performing the pick, and observing what the parent sees.

- **REQ-1**: The system offers exactly five ratings: G, PG, PG-13, R and NC-17, and no others.
- **REQ-2**: Every movie in the catalog carries exactly one of the five ratings; the catalog contains no movie with a missing or different rating.
- **REQ-3**: When the parent picks one rating, the system shows every movie in the catalog whose rating is the picked one.
- **REQ-4**: When the parent picks one rating, the system shows no movie whose rating differs from the picked one.
- **REQ-5**: One pick covers exactly one rating. *(Provisional: the intent's second open question is unanswered; see §3.)*
- **REQ-6**: The full list shows the newest movies first, where "newest" means the more recent release date. *(Assumption A-1.)*
- **REQ-7**: A filtered list follows the same rule as the full list: newest first. *(Assumption A-2; the intent orders only the full list.)*
- **REQ-8**: Two movies with the same release date appear in one fixed order that does not change between views.
- **REQ-9**: When no movie in the catalog has the picked rating, the parent sees an empty list and no error. *(Provisional: the intent's first open question; see §3.)*
- **REQ-10**: A picked value that is not one of the five ratings is refused, no movies are shown, and the five allowed ratings are named. *(Assumption A-10.)*
- **REQ-11**: Each pick works from the whole catalog: the movies shown depend only on the rating just picked, and repeating a pick shows the same movies again.
- **REQ-12**: The parent can pick a rating without an account, and no step of the feature asks for or keeps personal data.

## 2. User stories

### Story 1: Filter by rating

**As a** parent choosing a movie for my child,
**So that** I can see which movies I might allow without opening the movies one by one,
**I want** to pick one rating and see only the movies with that rating.

Acceptance criteria:
- **AC-1.1**: Picking any of the five ratings shows every catalog movie with that rating (REQ-3) and no movie with another rating (REQ-4).
- **AC-1.2**: One pick is the whole action: the filtered list appears without opening any single movie (REQ-5).
- **AC-1.3**: Picking a rating that no movie has shows an empty list, not an error (REQ-9, provisional per §3).
- **AC-1.4**: A rating outside the five is refused and the five allowed ratings are named (REQ-10).

### Story 2: Newest first

**As a** parent browsing the catalog,
**So that** recent releases meet my eye before older ones,
**I want** the full list, and any list I filter, to show the newest movies first.

Acceptance criteria:
- **AC-2.1**: The full list is ordered by release date, newest first (REQ-6).
- **AC-2.2**: A filtered list is ordered the same way (REQ-7).
- **AC-2.3**: Movies with the same release date keep one fixed order on every view (REQ-8).

### Story 3: No account, nothing stored

**As a** parent,
**So that** finding a movie costs no sign-up and hands over no one's details,
**I want** to pick a rating without an account and leave no personal data behind.

Acceptance criteria:
- **AC-3.1**: The whole flow works with no sign-in step (REQ-12).
- **AC-3.2**: No step asks for personal data, and the system keeps none (REQ-12).

## 3. Gherkin scenarios for Story 1

```gherkin
Feature: Filter movies by rating
  A parent picks one rating and sees only the movies with that rating,
  instead of opening the movies one by one.

  Background:
    Given a movie "Inception" rated "PG-13" released in 2010 is in the catalog
    And a movie "The Dark Knight" rated "PG-13" released in 2008 is in the catalog
    And a movie "Up" rated "PG" released in 2009 is in the catalog
    And a movie "Logan" rated "R" released in 2017 is in the catalog

  Scenario: Parent sees every movie with the picked rating (happy path)
    When I filter movies by rating "PG-13"
    Then I should see "Inception"
    And I should see "The Dark Knight"
    And I should not see "Up"
    And I should not see "Logan"

  Scenario: No movie has the picked rating (sad path; the empty list is the
    proposed answer to the intent's first open question, see §3 of the spec notes)
    When I filter movies by rating "G"
    Then I should see no movies

  Scenario: The picked rating is not one of the five (sad path)
    When I filter movies by rating "PG-14"
    Then I should see no movies
    And the allowed ratings G, PG, PG-13, R and NC-17 are named
```

## 4. Open questions carried over from the intent

These are the intent's own open questions. This spec does not answer them; it proposes defaults so the requirements stay testable, and marks every line that moves when the customer proxy decides.

- **Q1**: What should the parent see when no movie has the chosen rating? REQ-9 and AC-1.3 assume an empty list. If the customer wants a message instead, both change.
- **Q2**: Should several ratings be selectable at once? REQ-5 and AC-1.2 assume one rating per pick. If the customer wants several, REQ-3, REQ-4 and the happy path change.

## 5. Assumptions this spec made that are not in the intent

- **A-1**: "Newest" means the more recent release date, not the date the movie was added to the catalog. The intent uses "newest" without defining it; confirm with the customer proxy.
- **A-2**: The filtered list is ordered newest first, like the full list. The intent states the order only for the full list.
- **A-3**: Every movie already has one of the five ratings and a release date, so every movie fits both the filter and the order. The intent names no movie without either.
- **A-4**: "Picks one rating" means exactly one rating per pick; no second rating can join a pick until Q2 is answered.
- **A-5**: The empty list in REQ-9 is this spec's proposal for Q1, not the customer's answer.
- **A-6**: Rating labels are written and matched exactly as G, PG, PG-13, R, NC-17; variants such as "PG13" or "pg-13" are not ratings.
- **A-7**: The catalog does not change while a pick is made, and a pick never changes the catalog. This is the basis of REQ-11.
- **A-8**: The behaviour is observed through the existing Rotten Potatoes catalog (Movie, Rating, MovieCatalog from L2); the intent describes no web page, so "sees" means the list a pick returns, not a screen.
- **A-9**: "Quickly" is read as "fewer steps": one pick replaces opening movies one by one. The spec sets no time target because the intent gives none.
- **A-10**: REQ-10 assumes a value outside the five can reach the system at all. If the parent can only ever pick from the five, REQ-10 cannot occur and should be cut.

## 6. Areas of concern

- **Q1 and Q2 are unresolved.** REQ-5, REQ-9, AC-1.2 and AC-1.3 all move with the customer proxy's answers; implementing before answering risks rework.
- **"Newest" is undefined (A-1).** Release date versus added date changes REQ-6 completely; the question must reach the customer proxy.
- **Nothing measures the problem solved.** The intent says choosing "takes too long", but sets no step count, list size or time budget, so no test can show that parents stop giving up.
- **Rating is not the same as suitability.** A G or PG label does not guarantee this parent accepts the content; the filter sorts by label and judges nothing.
- **Only five MPAA labels exist here.** A movie rated in another scheme, or not rated at all, cannot be placed honestly; per REQ-2 it is excluded entirely. The customer should confirm that exclusion is intended.
- **Equal release dates have no tie-break rule.** REQ-8 demands stability only, so two implementations could order the same pair differently and both pass.
- **One customer proxy stands behind the whole intent.** No other parent was asked; the requirements may not generalize.
- **REQ-12 is only provable at the level of this week's classes.** With no user-facing system yet, "no sign-in, no personal data" cannot be shown end to end.
- **Scope guard.** The intent rules out login and profiles; nothing here should grow into accounts, age profiles or recommendations. The feature stays one pick over one catalog.


**3.1: Filter Movies by Rating**

As a **parent choosing a movie for my child**

So that **I can see which movies I might allow my child to watch without opening movies one by one**

I want to **pick one rating and see only movies with that rating**

Happy: **When I select a rating such as PG-13, the system shows every movie rated PG-13 and does not show movies with other ratings.**

**3.2: Show Newest Movies First**

As a **parent browsing the movie catalog**

So that **I can see recent movie releases before older movies**

I want **the full movie list to show the newest movies first, based on the release date.**

Sad path of card 1: **When I select a rating that no movie has, the system shows an empty list and no error message. (Proposed answer to Open Question Q1; pending customer confirmation.)**