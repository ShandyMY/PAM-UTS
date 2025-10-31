package lat.pam.myrecyclerviewdicoding.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import lat.pam.myrecyclerviewdicoding.R

class WelcomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_welcome)

        val btnStart: Button = findViewById(R.id.btn_start)
        btnStart.setOnClickListener {
            startActivity(Intent(this, ChoiceActivity::class.java))
            finish()
        }
    }
}