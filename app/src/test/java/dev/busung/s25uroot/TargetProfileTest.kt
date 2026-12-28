package dev.busung.s25uroot

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TargetProfileTest {
    private val profile = TargetProfile(
        profileId = "galaxy-s25-series-kernel-6.6.98",
        displayName = "Galaxy S25 series",
        models = setOf("SM-S931B", "SM-S938N"),
        kernelVersions = setOf("6.6.98"),
        exploit = RemoteArtifact("https://example.invalid/exploit", 1),
        kernelSu = RemoteArtifact("https://example.invalid/ksud", 1),
    )

    @Test
    fun matchesRegionalS25OnSameKernelVersion() {
        assertTrue(profile.matches(snapshot("SM-S931B", "6.6.98-android15-8-build-a")))
        assertTrue(profile.matches(snapshot("SM-S938N", "6.6.98-android15-8-build-b")))
    }

    @Test
    fun rejectsUnlistedModelOrKernelVersion() {
        assertFalse(profile.matches(snapshot("SM-S928B", "6.6.98-android15-8-build")))
        assertFalse(profile.matches(snapshot("SM-S938N", "6.6.102-android15-8-build")))
    }

    @Test
    fun matchesAfze1S918bOnSameKernelBuild() {
        val afze1 = TargetProfile(
            profileId = "dm3q-S918BXXSAFZE1",
            displayName = "Galaxy S23 Ultra SM-S918B (S918BXXSAFZE1)",
            models = setOf("SM-S918B"),
            kernelVersions = setOf("5.15.189"),
            exploit = RemoteArtifact("https://example.invalid/exploit", 1),
            kernelSu = RemoteArtifact("https://example.invalid/ksud", 1),
        )
        // AFZE1 ships kernel build 33413713, identical to AFZF5.
        assertTrue(afze1.matches(snapshot("SM-S918B", "5.15.189-android13-8-33413713-abS918BXXSAFZE1")))
        assertFalse(afze1.matches(snapshot("SM-S9180", "5.15.189-android13-8-33413713-abS918BXXSAFZE1")))
        assertFalse(afze1.matches(snapshot("SM-S918B", "5.15.153-android13-8-build")))
    }

    private fun snapshot(
        model: String,
        kernelRelease: String,
    ) = DeviceSnapshot(
        manufacturer = "samsung",
        model = model,
        device = "unused",
        kernelRelease = kernelRelease,
        kernelVersionInfo = "#1 SMP PREEMPT",
        machine = "aarch64",
        buildId = "BP4A.251205.006.S938BCZG1",
        fingerprint = "samsung/example",
        androidRelease = "16",
        sdk = 36,
        abi = "arm64-v8a",
        pageSize = 4096,
    )
}
