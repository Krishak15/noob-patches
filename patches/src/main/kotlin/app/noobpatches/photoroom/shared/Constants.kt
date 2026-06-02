package app.paresh.patches.photoroom.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {

    val COMPATIBILITY_PHOTOROOM = Compatibility(
        name = "PhotoRoom",
        packageName = "com.photoroom.app",
        apkFileType = ApkFileType.XAPK,
        appIconColor = 0x000000,
        targets = listOf(
            AppTarget(version = "2025.47.04")
        )
    )
}