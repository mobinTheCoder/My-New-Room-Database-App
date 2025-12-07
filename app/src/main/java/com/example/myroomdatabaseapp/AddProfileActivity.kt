package com.example.myroomdatabaseapp


import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider

class AddProfileActivity : AppCompatActivity() {

    private lateinit var profileViewModel: UserProfileViewModel

    private lateinit var nameEditText: EditText
    private lateinit var emailEditText: EditText
    private lateinit var dobEditText: EditText
    private lateinit var districtEditText: EditText
    private lateinit var mobileEditText: EditText
    private lateinit var addButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_profile)

        // Initialize ViewModel
        profileViewModel = ViewModelProvider(this)[UserProfileViewModel::class.java]

        // Initialize views
        nameEditText = findViewById(R.id.profileNameEt)
        emailEditText = findViewById(R.id.profileEmailEt)
        dobEditText = findViewById(R.id.profileDOBEt)
        districtEditText = findViewById(R.id.profileDistrictEt)
        mobileEditText = findViewById(R.id.profilemobileEt)
        addButton = findViewById(R.id.addBtn)

        // Handle button click
        addButton.setOnClickListener {
            saveProfile()
        }
    }

    private fun saveProfile() {
        val name = nameEditText.text.toString().trim()
        val email = emailEditText.text.toString().trim()
        val dob = dobEditText.text.toString().trim()
        val district = districtEditText.text.toString().trim()
        val mobile = mobileEditText.text.toString().trim()

        // Validate input
        if (name.isEmpty() || email.isEmpty() || dob.isEmpty() || district.isEmpty() || mobile.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        // Create UserProfile object
        val userProfile = UserProfile(
            id = 0, // Room will auto-generate ID
            name = name,
            email = email,
            dob = dob,
            district = district,
            mobile = mobile
        )

        // Insert into database
        profileViewModel.insertUserProfile(userProfile)
        Toast.makeText(this, "Profile added successfully", Toast.LENGTH_SHORT).show()

        // Close activity
        finish()
    }
}
