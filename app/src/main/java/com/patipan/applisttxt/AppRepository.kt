package com.patipan.applisttxt

import android.content.Context
import android.content.pm.ApplicationInfo
import android.content.pm.PackageInfo
import android.content.pm.PackageManager
import android.os.Build

data class InstalledApp(
    val name: String,
    val packageName: String,
    val versionName: String,
    val isSystem: Boolean
)

object AppRepository {

    /** อ่านรายชื่อแอป — ช้าได้ ต้องเรียกจาก background thread */
    fun load(context: Context): List<InstalledApp> {
        val pm = context.packageManager
        return installedPackages(pm).mapNotNull { pkg ->
            val info = pkg.applicationInfo ?: return@mapNotNull null
            InstalledApp(
                name = runCatching { pm.getApplicationLabel(info).toString() }
                    .getOrDefault(pkg.packageName),
                packageName = pkg.packageName,
                versionName = pkg.versionName.orEmpty(),
                isSystem = (info.flags and ApplicationInfo.FLAG_SYSTEM) != 0
            )
        }.sortedBy { it.name.lowercase() }
    }

    @Suppress("DEPRECATION")
    private fun installedPackages(pm: PackageManager): List<PackageInfo> =
        if (Build.VERSION.SDK_INT >= 33) {
            pm.getInstalledPackages(PackageManager.PackageInfoFlags.of(0))
        } else {
            pm.getInstalledPackages(0)
        }

    /** แปลงเป็นข้อความ TSV (คั่นด้วย Tab) พร้อมหัวตาราง */
    fun toTsv(apps: List<InstalledApp>): String = buildString {
        append("App Name\tPackage Name\tVersion\tType\n")
        apps.forEach {
            append(clean(it.name)).append('\t')
                .append(it.packageName).append('\t')
                .append(clean(it.versionName)).append('\t')
                .append(if (it.isSystem) "System" else "User").append('\n')
        }
    }

    private fun clean(s: String) = s.replace(Regex("[\\t\\r\\n]+"), " ")
}
