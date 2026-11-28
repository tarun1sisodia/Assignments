---
name: anti-slop-code
description: Keep Java, XML and Gradle changes direct, simple and verified.
---

# Anti-slop code

- Read the files related to the change before editing.
- Use Android SDK APIs already available in the project. Avoid dependencies without a concrete need.
- Do not leave fake data, placeholder behaviour, empty event handlers or controls that do nothing.
- Prefer clear Java methods and XML layouts that a student can explain.
- Remove duplicate and unreachable code in the files being changed.
- Remove comments that narrate code. Keep comments explaining a platform constraint or workaround.
- Catch only errors that can be handled at that point. Never hide them in an empty catch.
- Avoid one-use wrappers, speculative interfaces, nested ternaries and compressed one-line methods.
- Search for existing code before adding a second implementation.
- Build the debug APK after code, resource, manifest or Gradle changes.
- Report the commands run and their results. Source inspection is not proof of a successful build.

This project version follows the anti-slop-code guidance at:
https://github.com/Quegenx/agent-skills/tree/main/skills/anti-ai-slop
