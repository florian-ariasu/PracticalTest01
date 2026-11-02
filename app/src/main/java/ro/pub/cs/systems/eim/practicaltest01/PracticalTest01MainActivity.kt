package ro.pub.cs.systems.eim.practicaltest01

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class PracticalTest01MainActivity : AppCompatActivity() {
    private lateinit var firstCounterTextView: EditText
    private lateinit var secondCounterTextView: EditText

    private lateinit var firstButton: Button
    private lateinit var secondButton: Button

    private var firstCounter = 0
    private var secondCounter = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_practical_test01_main)

        firstCounterTextView = findViewById(R.id.first_counter_text_view)
        secondCounterTextView = findViewById(R.id.second_counter_text_view)

        firstButton = findViewById(R.id.first_button)
        secondButton = findViewById(R.id.second_button)

        firstButton.setOnClickListener {
            firstCounter++
            firstCounterTextView.setText(firstCounter.toString())
        }

        secondButton.setOnClickListener {
            secondCounter++
            secondCounterTextView.setText(secondCounter.toString())
        }
    }
}