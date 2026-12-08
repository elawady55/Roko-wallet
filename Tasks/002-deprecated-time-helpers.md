# Replace deprecated date and time helpers

Status: todo

Inject `TimeProvider` / `TimeConverter` (decided 2026-12-08). Keep UTC behavior: `utcNow().atZone(ZoneOffset.UTC)`. The six feature ViewModels already use it for `timeNowUTC` / `dateNowUTC`.

Split from task 001. Line numbers are from the 2026-12-08 scan.

## shared/base

`com/ivy/base/legacy/DateTimeUtil.kt`

- [ ] `ZonedDateTime.format` (fun), line 10
- [ ] `Long.epochMilliToDateTime` (fun), line 15
- [ ] `LocalDateTime.toEpochMilli` (fun), line 19

`com/ivy/base/time/TimeConversionExt.kt`

- [ ] `Instant.convertToLocal` (fun), line 7

## temp/legacy-code

`com/ivy/legacy/utils/DateExt.kt`

- [ ] `timeNowUTC` (fun), line 26
- [ ] `dateNowUTC` (fun), line 34
- [ ] `LocalDateTime.formatNicely` (fun), line 45
- [ ] `LocalDate.formatNicely` (fun), line 147
- [ ] `LocalDateTime.convertLocalToUTC` (fun), line 228

## temp/old-design

`com/ivy/design/api/IvyUI.kt`

- [ ] `LocalTimeConverter` (val), line 22
- [ ] `LocalTimeProvider` (val), line 26
- [ ] `LocalTimeFormatter` (val), line 30
- [ ] `IvyUI` (fun), line 34
- [ ] `ivyContext` (fun), line 86

## Notes
