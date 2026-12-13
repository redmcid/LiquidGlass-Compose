package dev.redmcid.liquidglass.demo

import android.app.Application
import android.content.Context
import android.os.Build
import java.io.PrintWriter
import java.io.StringWriter
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object AppLogger {
    private const val EVENT_LOG_FILE = "liquidglass-events.txt"
    private const val CRASH_LOG_FILE = "liquidglass-crash.txt"
    private val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.US)

    fun event(context: Context, message: String) {
        append(context, "I", message)
    }

    fun initialize(context: Context) {
        val file = context.getFileStreamPath(EVENT_LOG_FILE)
        if (!file.exists()) {
            append(context, "I", "Aplikasi dimulai")
        }
    }

    fun readEventLog(context: Context): String =
        readFile(context, EVENT_LOG_FILE).ifBlank { "Belum ada event aplikasi." }

    fun readCrashLog(context: Context): String =
        readFile(context, CRASH_LOG_FILE)

    fun hasCrash(context: Context): Boolean =
        context.getFileStreamPath(CRASH_LOG_FILE).exists()

    fun clearLogs(context: Context) {
        context.getFileStreamPath(CRASH_LOG_FILE).delete()
        context.getFileStreamPath(EVENT_LOG_FILE).delete()
    }

    fun installCrashReporter(application: Application) {
        initialize(application)
        val originalHandler = Thread.getDefaultUncaughtExceptionHandler()
        Thread.setDefaultUncaughtExceptionHandler { thread, throwable ->
            try {
                val report = buildString {
                    append("Uncaught exception\n")
                    append("Waktu: ").append(dateFormat.format(Date())).append('\n')
                    append("Thread: ").append(thread.name).append('\n')
                    append("Android: ").append(Build.VERSION.RELEASE)
                        .append(" (API ").append(Build.VERSION.SDK_INT).append(")\n")
                    append("Perangkat: ").append(Build.MANUFACTURER).append(' ')
                        .append(Build.MODEL).append('\n')
                    append("Package: ").append(application.packageName).append('\n')
                    append("App logger:\n").append(readEventLog(application)).append("\n\n")
                    append("Stack trace:\n")
                    append(throwableToString(throwable))
                }
                application.openFileOutput(CRASH_LOG_FILE, Context.MODE_PRIVATE).use {
                    it.write(report.toByteArray(Charsets.UTF_8))
                }
                append(application, "E", "Crash: ${throwable.javaClass.name}: ${throwable.message}")
                CrashActivity.launchAfterCrash(application)
            } catch (_: Throwable) {
                // The original handler must still run if diagnostic capture fails.
            } finally {
                originalHandler?.uncaughtException(thread, throwable)
            }
        }
    }

    private fun append(context: Context, level: String, message: String) {
        synchronized(this) {
            val line = "${dateFormat.format(Date())} $level $message\n"
            context.openFileOutput(
                EVENT_LOG_FILE,
                Context.MODE_APPEND,
            ).use { it.write(line.toByteArray(Charsets.UTF_8)) }
        }
    }

    private fun readFile(context: Context, name: String): String =
        try {
            context.openFileInput(name).bufferedReader(Charsets.UTF_8).use { it.readText() }
        } catch (_: Throwable) {
            ""
        }

    private fun throwableToString(throwable: Throwable): String =
        StringWriter().use { writer ->
            throwable.printStackTrace(PrintWriter(writer))
            writer.toString()
        }
}
