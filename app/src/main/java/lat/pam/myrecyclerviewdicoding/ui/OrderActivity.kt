package lat.pam.myrecyclerviewdicoding.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import lat.pam.myrecyclerviewdicoding.R

class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        val tvFoodName: TextView = findViewById(R.id.tv_food_name)
        val ivFood: ImageView = findViewById(R.id.iv_food)
        val btnNext: Button = findViewById(R.id.btn_next)

        // Ambil data dari MainActivity
        val foodName = intent.getStringExtra("FOOD_NAME")
        val foodPhoto = intent.getIntExtra("FOOD_PHOTO", 0)

        tvFoodName.text = foodName
        if (foodPhoto != 0) {
            ivFood.setImageResource(foodPhoto)
        }

        btnNext.setOnClickListener {
            startActivity(Intent(this, AddressActivity::class.java))
        }
    }
}