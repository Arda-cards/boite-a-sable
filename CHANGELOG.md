# changelog

[![Keep a Changelog](https://img.shields.io/badge/Keep%20a%20Changelog-1.0.0-informational)](https://keepachangelog.com/en/1.0.0/)
[![Semantic Versioning](https://img.shields.io/badge/Semantic%20Versioning-2.0.0-informational)](https://semver.org/spec/v2.0.0.html)
![clq validated](https://img.shields.io/badge/clq-validated-success)

Keep the newest entry at top, format date according to ISO 8601: `YYYY-MM-DD`.

Categories, defined in [changemap.json](.github/clq/changemap.json):

- *major* release trigger:
  - `Changed` for changes in existing functionality.
  - `Removed` for now removed features.
- *minor* release trigger:
  - `Added` for new features.
  - `Deprecated` for soon-to-be removed features.
- *bugfix* release trigger:
  - `Fixed` for any bugfixes.
  - `Security` in case of vulnerabilities.

A rule of thumb to decide whether a major release is necessary is: is a rollback possible? With this rule,
non-compatible API changes but also DB schema or Kubernetes changes could be triggers.

To deploy a feature branch, append user and ticket to version, for example `[1.3.2]` becomes `[1.3.2-dna-45]`
for user `dna` and ticket `45`. This must, of course, be reversed before merging to main.

## [0.0.7-dna-000] - 2026-11-30

### Fixed

- s/version/tag/

## [0.0.6] - 2026-11-30

### Fixed

- Rely more on standard components

## [0.0.5] - 2026-11-30

### Fixed

- Let's go!

## [0.0.4] - 2026-11-29

### Fixed

- Let's go!

## [0.0.3] - 2026-11-29

### Fixed

- Let's go!

## [0.0.2] - 2026-11-29

### Fixed

- Let's go!

## [0.0.1] - 2026-11-19

### Fixed

- Let's go!
