package lat.pam.myrecyclerviewdicoding.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import lat.pam.myrecyclerviewdicoding.R
import lat.pam.myrecyclerviewdicoding.adapter.FoodAdapter
import lat.pam.myrecyclerviewdicoding.data.FoodData

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val recyclerView: RecyclerView = findViewById(R.id.rv_food)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = FoodAdapter(FoodData.listFood) { food ->
            val intent = Intent(this, OrderActivity::class.java)
            intent.putExtra("FOOD_NAME", food.name)
            intent.putExtra("FOOD_PHOTO", food.photo)
            startActivity(intent)
        }
    }
}