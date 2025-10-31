package lat.pam.myrecyclerviewdicoding.ui

import lat.pam.myrecyclerviewdicoding.ui.ProfileActivity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import lat.pam.myrecyclerviewdicoding.R

class EditProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        val etName: EditText = findViewById(R.id.et_fullname)
        val etEmail: EditText = findViewById(R.id.et_email)
        val etPhone: EditText = findViewById(R.id.et_phone)
        val btnSave: Button = findViewById(R.id.btn_save)

        btnSave.setOnClickListener {
            val name = etName.text.toString()
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("NAME", name)
            startActivity(intent)
            finish()
        }
    }
}