package com.example.secondround

import android.content.Intent

import android.os.Bundle
import androidx.activity.ComponentActivity

import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.enableEdgeToEdge
import com.example.secondround.GridAdapter
import com.example.secondround.R
import com.example.secondround.databinding.ActivityDetailBinding
import com.example.secondround.databinding.ActivityMainBinding


class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)

        val artName = arrayOf("Keep Walking", "I play", "Is it Quiet?", "Courage", "What is different?"
        , "Buddapist", "Finding Nimo", "Winter", "Breakfast", "Happiness", "An Old Dog", "Competition",
            "World Cup", "Alone", "EDubane", "Strength", "Raffiki", "Crane", "Homeless",
            "Blue Door or Red Door", "I Am Dark", "Bite & Chew", "Wood", "Tree-House")
        val artImage = intArrayOf(
            R.drawable.walking,
            R.drawable.tunes,
            R.drawable.loud,
            R.drawable.brave,
            R.drawable.kind,R.drawable.one,R.drawable.two,R.drawable.three,R.drawable.four,R.drawable.five,
            R.drawable.six,R.drawable.seven,R.drawable.eight,R.drawable.nine,R.drawable.ten,R.drawable.eleven,
            R.drawable.twelf,R.drawable.thirteen,R.drawable.fouteen,R.drawable.fifteen,R.drawable.sixteen,R.drawable.seventeen,
            R.drawable.nineteen,R.drawable.twenty,

        )
        val artAuthor = arrayOf("John Smith", "Lena Gray", "Ava Dune", "Sam Hill", "Maya Lee",
            "Absolom Phiri", "Josh Nimmino", "Hope Shoz", "Jack Wolf", "Mum Vezi", "Bernard Zungu", "John John",
            "Zama Buthelezi", "Zanele Mbatha", "Katlego Phiri", "Sam Holdings", "Lion King", "Senzo Shoba",
            "Dante Riddick", "Neo Stone", "Beauty Batisa", "Robin Stickel", "Fakaza Mchunu", "Enric Hoze")
        val artYear = arrayOf("2021", "2020", "2023", "2019", "2022", "1970", "2023", "2007", "2003",
            "2015", "200", "1998", "2019", "2010", "2024", "2007", "1997", "2019", "2001", "2003",
            "1984","2021","2001", "2025")
        val artDescription = arrayOf(
            "A modern abstract representation of perseverance.",
            "A vibrant piece expressing the joy of music.",
            "A thought-provoking visual on noise and silence.",
            "Symbolizing bravery in uncertain times.",
            "An exploration of identity and diversity.",
            "HE walks with no fear.",
            "Comfort is the enemy of progress.",
            "Once a year i expect change.",
            "Early bird catches the worm.",
            "Money cant buy happiness?",
            "An old dog, taught me a new trick.",
            "Competition excites me.",
            "I miss that feeling, you know?",
            "You are never alone, when there is a cause.",
            "A Lovely paradise.",
            "In all that you do, you will need strength.",
            "Ungubani? Who are you? A question to expand your mind",
            "Ive not seen you before.",
            "Will it end, my pain and sorrows?",
            "Matrix, Blue pill or Red pill?",
            "I am dark and beautiful Beware!!",
            "Could you eat me three times a day?",
            "Jabula, be happy.",
            "Staying in?"
        )

        val gridAdapter = GridAdapter(this, artName, artImage)
        binding.gridView.adapter = gridAdapter

        binding.gridView.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, DetailActivity::class.java)
            intent.putExtra("image", artImage[position])
            intent.putExtra("name", artName[position])
            intent.putExtra("author", artAuthor[position])
            intent.putExtra("description", artDescription[position])
            intent.putExtra("year", artYear[position])
            startActivity(intent)
        }


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}


class DetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setSupportActionBar(binding.toolbar)


        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Artwork Details" // Optional: customize title


        binding = ActivityDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val imageResId = intent.getIntExtra("image", 0)
        val name = intent.getStringExtra("name")
        val author = intent.getStringExtra("author")
        val description = intent.getStringExtra("description")
        val year = intent.getStringExtra("year")

        binding.imageView.setImageResource(imageResId)
        binding.textView.text = name
        binding.authorView.text = author
        binding.descriptionView.text = description
        binding.yearView.text = year

    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}

