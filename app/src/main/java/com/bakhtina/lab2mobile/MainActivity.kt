package com.bakhtina.lab2mobile

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var currentIndex = 0

    private val artworks = listOf(
        Artwork(
            R.drawable.art_1,
            R.string.artwork_1_title,
            R.string.artwork_1_author,
            R.string.artwork_1_description
        ),
        Artwork(
            R.drawable.art_2,
            R.string.artwork_2_title,
            R.string.artwork_2_author,
            R.string.artwork_2_description
        ),
        Artwork(
            R.drawable.art_3,
            R.string.artwork_3_title,
            R.string.artwork_3_author,
            R.string.artwork_3_description
        )
    )

    private lateinit var artworkImageView: ImageView
    private lateinit var artworkTitleTextView: TextView
    private lateinit var artworkAuthorTextView: TextView
    private lateinit var previousButton: Button
    private lateinit var nextButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        currentIndex = savedInstanceState?.getInt(CURRENT_INDEX_KEY) ?: 0

        setContentView(R.layout.activity_main)

        artworkImageView = findViewById(R.id.artworkImageView)
        artworkTitleTextView = findViewById(R.id.artworkTitleTextView)
        artworkAuthorTextView = findViewById(R.id.artworkAuthorTextView)
        previousButton = findViewById(R.id.previousButton)
        nextButton = findViewById(R.id.nextButton)

        previousButton.setOnClickListener {
            if (currentIndex > FIRST_INDEX) {
                currentIndex--
                updateArtwork()
            }
        }

        nextButton.setOnClickListener {
            if (currentIndex < artworks.lastIndex) {
                currentIndex++
                updateArtwork()
            }
        }

        updateArtwork()
    }

    private fun updateArtwork() {
        val artwork = artworks[currentIndex]

        artworkImageView.setImageResource(artwork.imageResId)
        artworkImageView.contentDescription = getString(artwork.contentDescriptionResId)
        artworkTitleTextView.setText(artwork.titleResId)
        artworkAuthorTextView.setText(artwork.authorResId)

        previousButton.isEnabled = currentIndex > FIRST_INDEX
        nextButton.isEnabled = currentIndex < artworks.lastIndex
    }

    override fun onSaveInstanceState(outState: Bundle) {
        outState.putInt(CURRENT_INDEX_KEY, currentIndex)
        super.onSaveInstanceState(outState)
    }

    companion object {
        private const val CURRENT_INDEX_KEY = "current_index"
        private const val FIRST_INDEX = 0
    }
}