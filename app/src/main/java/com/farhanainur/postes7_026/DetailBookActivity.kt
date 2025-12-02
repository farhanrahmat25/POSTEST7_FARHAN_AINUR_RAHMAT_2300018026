package com.farhanainur.postes7_026

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.farhanainur.postes7_026.databinding.ActivityDetailBookBinding

class DetailBookActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailBookBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailBookBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val book = intent.getSerializableExtra("BOOK") as Book

        Glide.with(this).load(book.cover).transform(RoundedCorners(30)).into(binding.imgCoverDetail)

        binding.txtTitleDetail.text = book.title
        binding.txtOriginalTitle.text = "Original Title: ${book.originalTitle ?: "-"}"
        binding.txtReleaseDate.text = "Release: ${book.releaseDate}"
        binding.txtPages.text = "Pages: ${book.pages} pages"
        binding.txtDescription.text = book.description

        supportActionBar?.title = book.title
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }

    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}