package lat.pam.myrecyclerviewdicoding.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import lat.pam.myrecyclerviewdicoding.R

class AddressActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_address)

        val btnConfirm: Button = findViewById(R.id.btn_confirm)
        btnConfirm.setOnClickListener {
            startActivity(Intent(this, ThankYouActivity::class.java))
            finish()
        }
    }
}