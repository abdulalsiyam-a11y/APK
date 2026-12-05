package com.yourpackage

import android.content.Context
import android.content.IntentSender
import android.content.pm.PackageInstaller
import java.io.FileInputStream

fun installApkSilently(context: Context, apkPath: String) {
    val packageInstaller = context.packageManager.packageInstaller
    val sessionParams = PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL)
    sessionParams.setAppPackageName("com.target.app") // Replace with target APK package name

    val sessionId = packageInstaller.createSession(sessionParams)
    val session = packageInstaller.openSession(sessionId)

    // Read APK file
    val inputStream = FileInputStream(apkPath)
    val buffer = ByteArray(65536)
    var bytesRead: Int
    val outputStream = session.openWrite("package", 0, -1)

    while (inputStream.read(buffer).also { bytesRead = it } != -1) {
        outputStream.write(buffer, 0, bytesRead)
    }

    inputStream.close()
    outputStream.close()

    // Commit install (silent)
    session.commit(IntentSender().apply {
        packageInstaller.commitSession(sessionId, this, null, null)
    })

    // Disable uninstall
    val pm = context.packageManager
    pm.setApplicationEnabledSetting("com.target.app", PackageManager.COMPONENT_ENABLED_STATE_DISABLED, PackageManager.DONT_KILL_APP)
    pm.setApplicationEnabledSetting("com.target.app", PackageManager.COMPONENT_ENABLED_STATE_ENABLED, PackageManager.DONT_KILL_APP)
}