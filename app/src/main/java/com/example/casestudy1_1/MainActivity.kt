package project.casestudy1

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {
    private lateinit var textView: TextView
    private lateinit var changeButton: Button
    private var isOriginalText = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        textView = findViewById(R.id.textView)
        changeButton = findViewById(R.id.changeButton)

        changeButton.setOnClickListener {
            if (isOriginalText) {
                textView.text = getString(R.string.greeting_text)
            } else {
                textView.text = getString(R.string.hello_world)
            }
            isOriginalText = !isOriginalText
        }
    }
}