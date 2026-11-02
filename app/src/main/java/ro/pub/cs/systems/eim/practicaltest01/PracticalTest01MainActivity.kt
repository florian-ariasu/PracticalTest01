package ro.pub.cs.systems.eim.practicaltest01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.app.Activity
import android.content.Intent
import android.widget.Toast
import androidx.activity.result.ActivityResultLauncher
import androidx.activity.result.contract.ActivityResultContracts

class PracticalTest01MainActivity : AppCompatActivity() {
    companion object {
        private const val FIRST_COUNTER_KEY = "first_counter"
        private const val SECOND_COUNTER_KEY = "second_counter"
    }
    private lateinit var firstCounterTextView: EditText
    private lateinit var secondCounterTextView: EditText

    private lateinit var firstButton: Button
    private lateinit var secondButton: Button

    private var firstCounter = 0
    private var secondCounter = 0
    private lateinit var secondaryActivityLauncher: ActivityResultLauncher<Intent>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_practical_test01_main)

        secondaryActivityLauncher =
            registerForActivityResult(
                ActivityResultContracts.StartActivityForResult()
            ) { result ->
                val message = when (result.resultCode) {
                    Activity.RESULT_OK -> "Secondary activity: OK"
                    Activity.RESULT_CANCELED -> "Secondary activity: Cancel"
                    else -> "Unknown result"
                }

                Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
            }

        firstCounterTextView = findViewById(R.id.first_counter_text_view)
        secondCounterTextView = findViewById(R.id.second_counter_text_view)

        firstButton = findViewById(R.id.first_button)
        secondButton = findViewById(R.id.second_button)
        val secondaryActivityButton =
            findViewById<Button>(R.id.secondary_activity_button)

        secondaryActivityButton.setOnClickListener {
            val intent = Intent(
                this,
                PracticalTest01SecondaryActivity::class.java
            )

            intent.putExtra(
                PracticalTest01SecondaryActivity.TOTAL_ACCESSES,
                firstCounter + secondCounter
            )

            secondaryActivityLauncher.launch(intent)
        }

        if (savedInstanceState != null) {
            firstCounter = savedInstanceState.getInt(FIRST_COUNTER_KEY)
            secondCounter = savedInstanceState.getInt(SECOND_COUNTER_KEY)
        }

        firstCounterTextView.setText(firstCounter.toString())
        secondCounterTextView.setText(secondCounter.toString())

        firstButton.setOnClickListener {
            firstCounter++
            firstCounterTextView.setText(firstCounter.toString())
        }

        secondButton.setOnClickListener {
            secondCounter++
            secondCounterTextView.setText(secondCounter.toString())
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)

        outState.putInt(FIRST_COUNTER_KEY, firstCounter)
        outState.putInt(SECOND_COUNTER_KEY, secondCounter)
    }
}
