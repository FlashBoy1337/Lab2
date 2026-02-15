package com.example.lab2

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {


    private lateinit var artworkList: List<Artwork>
    private var currentIndex = 0
    private val KEY_INDEX = "artwork_index"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)


        artworkList = listOf(
            Artwork(R.drawable.art_van_gogh, getString(R.string.art1_title), getString(R.string.art1_author)),
            Artwork(R.drawable.art_da_vinci, getString(R.string.art2_title), getString(R.string.art2_author)),
            Artwork(R.drawable.art_hokusai, getString(R.string.art3_title), getString(R.string.art3_author)),
            Artwork(R.drawable.art_monet, getString(R.string.art4_title), getString(R.string.art4_author)),
            Artwork(R.drawable.art_aivazovsky, getString(R.string.art5_title), getString(R.string.art5_author))
        )

        if (savedInstanceState != null) {
            currentIndex = savedInstanceState.getInt(KEY_INDEX, 0)
        }

        displayArtwork()

        findViewById<Button>(R.id.btn_next).setOnClickListener {
            if (currentIndex < artworkList.size - 1) {
                currentIndex++
                displayArtwork()
            }
        }

        findViewById<Button>(R.id.btn_previous).setOnClickListener {
            if (currentIndex > 0) {
                currentIndex--
                displayArtwork()
            }
        }
    }

    private fun displayArtwork() {
        val currentArt = artworkList[currentIndex]


        val imageView = findViewById<ImageView>(R.id.artwork_image)
        val titleView = findViewById<TextView>(R.id.artwork_title)
        val authorView = findViewById<TextView>(R.id.artwork_author)


        imageView.setImageResource(currentArt.imageResId)
        titleView.text = currentArt.title
        authorView.text = currentArt.author


        imageView.contentDescription = currentArt.title



        findViewById<Button>(R.id.btn_previous).isEnabled = currentIndex != 0
        findViewById<Button>(R.id.btn_next).isEnabled = currentIndex != artworkList.size - 1
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(KEY_INDEX, currentIndex)
    }
}