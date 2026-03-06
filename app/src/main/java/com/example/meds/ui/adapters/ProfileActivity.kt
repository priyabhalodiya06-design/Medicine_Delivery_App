package com.example.meds.ui

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.meds.databinding.ActivityProfileBinding
import com.example.meds.db.dao.UserDao
import com.example.meds.model.User

class ProfileActivity : AppCompatActivity() {
    private lateinit var b: ActivityProfileBinding
    private lateinit var userDao: UserDao

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityProfileBinding.inflate(layoutInflater)
        setContentView(b.root)

        userDao = UserDao(this)

        // username passed from HomeActivity
        val username = intent.getStringExtra("username")

        if (username != null) {
            val user: User? = userDao.getUserByUsername(username)
            if (user != null) {
                b.tvAppName.text = "QuickMedicare"
                b.tvAppTagline.text = "Your health, our priority"

                b.tvFullName.text = "Full Name: ${user.fullName}"
                b.tvProfileName.text = "Username: ${user.username}"
                b.tvProfileEmail.text = "Email: ${user.email}"
                b.tvProfilePhone.text = "Phone: ${user.phone}"
                b.tvProfileId.text = "User ID: ${user.id}"
            } else {
                Toast.makeText(this, "User not found", Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, "No username received", Toast.LENGTH_SHORT).show()
        }
    }
}
