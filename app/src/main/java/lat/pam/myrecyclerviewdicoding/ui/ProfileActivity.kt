package lat.pam.myrecyclerviewdicoding.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import lat.pam.myrecyclerviewdicoding.R

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvHello: TextView = findViewById(R.id.tv_hello)
        val name = intent.getStringExtra("NAME")
        tvHello.text = "Hello, $name"
    }
}