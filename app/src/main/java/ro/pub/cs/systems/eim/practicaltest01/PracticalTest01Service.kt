package ro.pub.cs.systems.eim.practicaltest01

import android.app.Service
import android.content.Intent
import android.os.IBinder

import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import kotlin.math.sqrt
import kotlin.random.Random

import android.os.Handler
import android.os.Looper
import android.util.Log

class PracticalTest01Service : Service() {
    companion object {
        const val FIRST_COUNTER = "first_counter"
        const val SECOND_COUNTER = "second_counter"

        const val ACTION_1 = "ro.pub.cs.systems.eim.practicaltest01.ACTION_1"
        const val ACTION_2 = "ro.pub.cs.systems.eim.practicaltest01.ACTION_2"
        const val ACTION_3 = "ro.pub.cs.systems.eim.practicaltest01.ACTION_3"
    }

    private val handler = Handler(Looper.getMainLooper())

    private var firstCounter = 0
    private var secondCounter = 0

    private val broadcastRunnable = object : Runnable {
        override fun run() {
            sendBroadcastMessage(firstCounter, secondCounter)
            handler.postDelayed(this, 10_000)
        }
    }

    override fun onBind(intent: Intent?): IBinder? {
        return null
    }

    override fun onStartCommand(
        intent: Intent?,
        flags: Int,
        startId: Int
    ): Int {
        firstCounter = intent?.getIntExtra(FIRST_COUNTER, 0) ?: 0
        secondCounter = intent?.getIntExtra(SECOND_COUNTER, 0) ?: 0

        Log.d(
            "PracticalTest01Service",
            "Service started: firstCounter=$firstCounter, secondCounter=$secondCounter"
        )

        handler.removeCallbacks(broadcastRunnable)
        handler.post(broadcastRunnable)

        return START_NOT_STICKY
    }

    override fun onDestroy() {
        handler.removeCallbacks(broadcastRunnable)
        super.onDestroy()
    }

    private fun sendBroadcastMessage(
        firstCounter: Int,
        secondCounter: Int
    ) {
        val dateFormat = SimpleDateFormat(
            "yyyy-MM-dd HH:mm:ss",
            Locale.getDefault()
        )
        val currentDateTime = dateFormat.format(Date())

        val arithmeticMean = (firstCounter + secondCounter) / 2.0

        val geometricMean = sqrt(
            firstCounter.toDouble() * secondCounter.toDouble()
        )

        val actions = listOf(ACTION_1, ACTION_2, ACTION_3)
        val randomAction = actions[Random.nextInt(actions.size)]

        Log.d(
            "PracticalTest01Service",
            "Sending broadcast: action=$randomAction, " +
                    "date=$currentDateTime, " +
                    "arithmeticMean=$arithmeticMean, " +
                    "geometricMean=$geometricMean"
        )

        val broadcastIntent = Intent(randomAction)
        broadcastIntent.putExtra("date_time", currentDateTime)
        broadcastIntent.putExtra("arithmetic_mean", arithmeticMean)
        broadcastIntent.putExtra("geometric_mean", geometricMean)

        sendBroadcast(broadcastIntent)
    }
}