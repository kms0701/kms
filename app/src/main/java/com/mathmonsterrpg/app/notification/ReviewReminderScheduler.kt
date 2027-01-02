package com.mathmonsterrpg.app.notification

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.Worker
import androidx.work.WorkerParameters
import com.mathmonsterrpg.app.MainActivity
import com.mathmonsterrpg.app.R
import com.mathmonsterrpg.app.data.GameRepository
import java.time.LocalDate
import java.util.concurrent.TimeUnit

object ReviewReminderScheduler {
    private const val WORK_NAME = "edumonster_daily_review_reminder"
    const val CHANNEL_ID = "edumonster_review_channel"
    const val NOTIFICATION_ID = 1024

    fun syncSchedule(context: Context, enabled: Boolean) {
        val workManager = WorkManager.getInstance(context)
        if (!enabled) {
            workManager.cancelUniqueWork(WORK_NAME)
            return
        }
        val request = PeriodicWorkRequestBuilder<ReviewReminderWorker>(24, TimeUnit.HOURS)
            .setInitialDelay(12, TimeUnit.HOURS)
            .build()
        workManager.enqueueUniquePeriodicWork(
            WORK_NAME,
            ExistingPeriodicWorkPolicy.UPDATE,
            request
        )
    }
}

class ReviewReminderWorker(
    appContext: Context,
    params: WorkerParameters
) : Worker(appContext, params) {

    override fun doWork(): Result {
        val repo = GameRepository(applicationContext)
        val progress = repo.loadProgress()
        if (!progress.reviewReminderEnabled) return Result.success()

        val today = LocalDate.now().toString()
        val dueCount = progress.wrongNotes.count {
            it.nextReviewDate.isBlank() || it.nextReviewDate <= today
        }
        if (dueCount <= 0) return Result.success()

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val granted = ContextCompat.checkSelfPermission(
                applicationContext,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
            if (!granted) return Result.success()
        }

        ensureChannel()

        val launchIntent = Intent(applicationContext, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            applicationContext,
            0,
            launchIntent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val notification = NotificationCompat.Builder(applicationContext, ReviewReminderScheduler.CHANNEL_ID)
            .setSmallIcon(R.mipmap.ic_launcher)
            .setContentTitle("📒 에듀몬스터 오답 복습 시간!")
            .setContentText("오늘 복습할 오답 문제가 ${dueCount}개 기다리고 있어요! 복습하고 골드 보상을 받아요!")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setContentIntent(pendingIntent)
            .setAutoCancel(true)
            .build()

        try {
            NotificationManagerCompat.from(applicationContext)
                .notify(ReviewReminderScheduler.NOTIFICATION_ID, notification)
        } catch (_: SecurityException) {
            // Permission revoked at runtime
        }
        return Result.success()
    }

    private fun ensureChannel() {
        val manager = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager
            ?: return
        if (manager.getNotificationChannel(ReviewReminderScheduler.CHANNEL_ID) == null) {
            val channel = NotificationChannel(
                ReviewReminderScheduler.CHANNEL_ID,
                "오답 복습 리마인더",
                NotificationManager.IMPORTANCE_DEFAULT
            ).apply {
                description = "1일·3일·7일 간격 오답 복습 시기를 알려드려요."
            }
            manager.createNotificationChannel(channel)
        }
    }
}
