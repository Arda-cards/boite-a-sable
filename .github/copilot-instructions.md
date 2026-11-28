**MUST** avoid including redundant comments which are tautological or self-demonstrating (e.g. cases where it is easily
parseable what the code does at a glance or its function name giving sufficient information as to what the code does, so
the comment does nothing other than waste user time)

**ALWAYS** use Red/Green TDD

**ALWAYS** keep all the files, don't commit them

**ALWAYS** validate change with a `gradlew clean build`

When reviewing `CHANGELOG.md`, accept version without a leading `v`, for example `- Bump ... from 4 to 5`.

In GitHub workflows, `runner.debug` is set only if debug logging is enabled, and always has the value of `1`.
