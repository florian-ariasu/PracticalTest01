
package ro.pub.cs.systems.eim.practicaltest01

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class PracticalTest01SecondaryActivity : AppCompatActivity() {
    companion object {
        const val TOTAL_ACCESSES = "total_accesses"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_practical_test01_secondary)

        var totalAccessesTextView =
            findViewById<TextView>(R.id.total_accesses_text_view)

        val okButton = findViewById<Button>(R.id.ok_button)
        val cancelButton = findViewById<Button>(R.id.cancel_button)

        val totalAccesses = intent.getIntExtra(TOTAL_ACCESSES, 0)

        totalAccessesTextView.text = "Total accesses: $totalAccesses"

        okButton.setOnClickListener {
            setResult(Activity.RESULT_OK)
            finish()
        }

        cancelButton.setOnClickListener {
            setResult(Activity.RESULT_CANCELED)
            finish()
        }
    }
}
