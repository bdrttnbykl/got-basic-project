package com.example.myapplication3
import com.example.myapplication3.data.CharacterSeedData

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.myapplication3.data.HouseData
import com.example.myapplication3.databinding.ActivityMainBinding
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.recyclerView.layoutManager = LinearLayoutManager(this)

        binding.recyclerView.adapter = HouseAdapter(HouseData.houses) { house ->
            val intent = Intent(this, HouseMembersActivity::class.java)
            intent.putExtra("house_name", house.name)
            startActivity(intent)
        }

        lifecycleScope.launch {
            val db = CharacterDatabase.getDatabase(this@MainActivity)

            withContext(Dispatchers.IO) {
                if (db.characterDao().getCount() == 0) {
                    db.characterDao().insertAll(
                        CharacterSeedData.characters
                    )
                }
            }
        }
    }
}
