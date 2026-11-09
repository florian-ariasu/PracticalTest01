package ro.pub.cs.systems.eim.practicaltest01

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.util.Log

class PracticalTest01Receiver : BroadcastReceiver() {
    companion object {
        private const val TAG = "PracticalTest01"
    }

    override fun onReceive(context: Context, intent: Intent) {
        val dateTime = intent.getStringExtra("date_time")
        val arithmeticMean = intent.getDoubleExtra("arithmetic_mean", 0.0)
        val geometricMean = intent.getDoubleExtra("geometric_mean", 0.0)

        Log.d(
            TAG,
            "Received broadcast: ${intent.action}, " +
                    "Date: $dateTime, " +
                    "Arithmetic mean: $arithmeticMean, " +
                    "Geometric mean: $geometricMean"
        )
    }
}