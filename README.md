# java-timer

A countdown timer for the terminal, written in plain Java with no dependencies.

## Run

Needs Java 11 or newer.

```
javac -d out src/*.java
java -cp out Timer 25m Focus
```

```
Focus [##########--------------------] 00:16:40
```

It beeps when the time is up. Press Ctrl+C to stop early.

## Durations

| Input | Meaning |
| --- | --- |
| `90` | 90 seconds |
| `45s` | 45 seconds |
| `5m` | 5 minutes |
| `1h30m` | 1 hour 30 minutes |

## Structure

- `DurationParser.java` turns text like `1h30m` into a `Duration`
- `Timer.java` runs the countdown and draws the progress bar
