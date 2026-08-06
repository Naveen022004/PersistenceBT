# Implementation Plan - Fix Gradle Sync PKIX / Versioning Issues

The project is experiencing a `PKIX path building failed` error during Gradle sync. This indicates that the JVM running Gradle cannot verify the SSL certificate of the Maven repositories. Additionally, there are version inconsistencies and missing plugin declarations that might be contributing to resolution failures.

## User Review Required

> [!IMPORTANT]
> The `PKIX path building failed` error is typically an environment-level issue (e.g., corporate firewall, proxy, or outdated JDK trust store). While the proposed changes aim to fix the project configuration and align versions, you may still need to ensure your IDE is using a JDK with updated certificates (e.g., the Embedded JDK in Android Studio).

> [!WARNING]
> I am proposing to downgrade AGP and Kotlin to the latest stable versions identified (`8.13.0` and `2.4.10` respectively) as the currently specified versions (`9.3.1` and `2.2.10`) appear to be experimental or inconsistent, which might be causing redirects to untrusted repository mirrors.

## Proposed Changes

### Build Configuration

#### [MODIFY] [libs.versions.toml](file:///D:/PersistanceBT/gradle/libs.versions.toml)
- Update `agp` to `8.13.0`.
- Update `kotlin` to `2.4.10`.
- Update `composeBom` to `2026.06.01`.
- Add `kotlin-android` plugin definition.

#### [MODIFY] [build.gradle.kts](file:///D:/PersistanceBT/build.gradle.kts)
- Add the `kotlin-android` plugin to the top-level plugins block.

#### [MODIFY] [app/build.gradle.kts](file:///D:/PersistanceBT/app/build.gradle.kts)
- Add the `kotlin-android` plugin.
- Ensure `compileSdk` and `targetSdk` are set to stable versions (e.g., 35/36) if `release(36)` is causing issues.

#### [MODIFY] [gradle.properties](file:///D:/PersistanceBT/gradle.properties)
- Add SSL/TLS protocol properties to help with handshake issues.

#### [MODIFY] [settings.gradle.kts](file:///D:/PersistanceBT/settings.gradle.kts)
- Simplify repository configuration to ensure Kotlin dependencies can be resolved from Maven Central without restriction.

## Verification Plan

### Automated Tests
- Run `gradle_sync` to verify that the project configuration completes successfully.
- Run `app:assembleDebug` to verify that the project builds.

### Manual Verification
- Verify that the IDE no longer shows sync errors in the Build tool window.
