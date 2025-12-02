package com.farhanainur.postes7_026

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.bumptech.glide.load.engine.DiskCacheStrategy
import com.bumptech.glide.load.resource.bitmap.RoundedCorners
import com.bumptech.glide.request.RequestOptions
import com.farhanainur.postes7_026.databinding.ItemBookBinding

class BookAdapter(private var list:List<Book>) : RecyclerView.Adapter<BookAdapter.ViewHolder>() {
    private val glideOptions = RequestOptions()
        .placeholder(R.drawable.placeholder_book)   // saat loading
        .error(R.drawable.error_book)               // kalau gagal
        .diskCacheStrategy(DiskCacheStrategy.ALL)   // cache gambar
        .centerCrop()

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ViewHolder {
        val binding = ItemBookBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(
        holder: ViewHolder,
        position: Int
    ) {
        holder.bind(list[position])
    }

    override fun getItemCount(): Int {
        return list.size
    }

    inner class ViewHolder(val binding: ItemBookBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(book: Book) {
            binding.txtTitle.text = book.title
            binding.txtRelease.text = book.releaseDate

            Glide.with(binding.root.context)
                .load(book.cover)
                .apply(glideOptions)
                .placeholder(R.drawable.placeholder_book)
                .error(R.drawable.error_book)
                .centerCrop()
                .transform(RoundedCorners(16))
                .into(binding.imgCover)

            // KETIKA ITEM DIKLIK → BUKA DETAIL
            binding.root.setOnClickListener {
                val context = binding.root.context
                val intent = Intent(context, DetailBookActivity::class.java).apply {
                    putExtra("BOOK", book)
                }
                context.startActivity(intent)
            }
        }
    }
}