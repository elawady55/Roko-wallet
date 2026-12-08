# Replace deprecated date and time helpers

Status: done

Inject `TimeProvider` / `TimeConverter` (decided 2026-12-08). Keep UTC behavior: `utcNow().atZone(ZoneOffset.UTC)`. The six feature ViewModels already use it for `timeNowUTC` / `dateNowUTC`.

Split from task 001. Line numbers are from the 2026-12-08 scan.

## shared/base

`com/ivy/base/legacy/DateTimeUtil.kt`

- [x] `ZonedDateTime.format` (fun), line 10
- [x] `Long.epochMilliToDateTime` (fun), line 15
- [x] `LocalDateTime.toEpochMilli` (fun), line 19

`com/ivy/base/time/TimeConversionExt.kt`

- [x] `Instant.convertToLocal` (fun), line 7

## temp/legacy-code

`com/ivy/legacy/utils/DateExt.kt`

- [x] `timeNowUTC` (fun), line 26
- [x] `dateNowUTC` (fun), line 34
- [x] `LocalDateTime.formatNicely` (fun), line 45
- [x] `LocalDate.formatNicely` (fun), line 147
- [x] `LocalDateTime.convertLocalToUTC` (fun), line 228

## Notes

- 2026-12-08: 5 of 14 removed; build and unit tests pass.
- Blocked on decisions: `timeNowUTC`/`dateNowUTC`/`formatNicely` are used inside composables and plain models, where injecting means `LocalTimeProvider` (deprecated) or changing many signatures. `LocalTime*`, `IvyUI` and `ivyContext` are the root of the old design system and can only go after task 005.
- 2026-12-08: finished. The time helpers are now `TimeProvider` extensions (`utcDateTimeNow`, `utcDateNow`) or take a `TimeProvider`; build and unit tests pass. The `LocalTime*`, `IvyUI` and `ivyContext` items moved to task 005.
