# U.S. States Search — Boyer–Moore (Bad Character Rule)

A simple Java console app that joins the names of the 50 U.S. states into a single text and searches a user-provided pattern using the **Boyer–Moore bad character rule only**.  
Search is **case-sensitive**, and indices reported are **0-based**.

---

## Project Root

This project’s root directory is **`bm-states-search`**.

```
bm-states-search/
  src/
    gm/
      Main.java
      BoyerMoore.java
      States.java
  out/               # compilation output (created on build)
```

All sources use `package gm;`.

---

## Build & Run

From the project root (`bm-states-search`):

```bash
cd bm-states-search
javac -d out src/gm/*.java
java -cp out gm.Main
```

## How It Works (Menu)

After launching the app you’ll see:

1. **Display the text**  
   Prints the 50 state names as **one string** joined by `", "` (comma + space).
2. **Search**  
   Prompts for a non-empty pattern and searches with **Boyer–Moore (bad character rule)**, printing a list of **start indices (0-based)**. Overlapping matches are allowed.
3. **Exit program**  
   Quits the application.

---

## Key Specifications

- **Input text**: `States.java` holds all 50 state names. `getText()` returns a single string joined by `", "`.
- **Search algorithm**: Boyer–Moore (bad character rule only).
  - ASCII 256 last-occurrence table (unseen chars = −1).
  - Mismatch shift: `max(1, j - last[textChar])`.
  - On a match, the search **advances by 1** to detect overlapping matches.
- **Matching rules**:
  - **Case-sensitive** (e.g., `"al"` does **not** match `"Alabama"`).
  - **0-based indices**.
  - **Empty pattern** is rejected with a message.

---

## Files

- `gm/States.java` — 50 states array; `getText()` returns the single joined string.  
- `gm/BoyerMoore.java` — bad character rule implementation; `search(text, pattern)` returns `List<Integer>` of match start indices.  
- `gm/Main.java` — console UI (menu, display/search/exit).

---

## Sample Tests

- **Hit examples**: `"ana"`, `"New"`, `"is"`  
- **No-hit example**: `"xyzq"`  
- **Case sensitivity**: `"AL"` may hit; `"al"` won’t (by design).  
- **Empty input**: prompts user to try again.

---

## Known Design Choices

- Last-occurrence table assumes ASCII (sufficient for letters, comma, and space used here).
- After a match, the search moves by **+1** to capture overlapping matches (favoring clarity/reproducibility over maximal BM shift).

---

## Assignment Compliance

- **Text**: 50 U.S. states → single string via `States.getText()`.  
- **Search**: Boyer–Moore **bad character rule** → `BoyerMoore.search()`.  
- **Menu**: Display / Search / Exit → implemented in `Main`.  
- **Runtime**: Plain Java console app.

---