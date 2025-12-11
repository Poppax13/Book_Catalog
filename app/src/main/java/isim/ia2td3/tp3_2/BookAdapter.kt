package isim.ia2td3.tp3_2

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.card.MaterialCardView

class BookAdapter(
    private var books: List<Book>,
    private val onBookClick: (Book) -> Unit,
    private val onAcquireClick: (Book) -> Unit,
    private val onFavoriteClick: (Book) -> Unit,
    private val onCallOwnerClick: (Book) -> Unit
) : RecyclerView.Adapter<BookAdapter.BookViewHolder>() {

    inner class BookViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val cardView: MaterialCardView = itemView.findViewById(R.id.bookCard)
        val coverImage: ImageView = itemView.findViewById(R.id.bookCover)
        val titleText: TextView = itemView.findViewById(R.id.bookTitle)
        val authorText: TextView = itemView.findViewById(R.id.bookAuthor)
        val genreText: TextView = itemView.findViewById(R.id.bookGenre)
        val ratingText: TextView = itemView.findViewById(R.id.bookRating)
        val priceText: TextView = itemView.findViewById(R.id.bookPrice)
        val btnAcquire: com.google.android.material.button.MaterialButton = itemView.findViewById(R.id.btnAcquire)
        val btnFavorite: com.google.android.material.button.MaterialButton = itemView.findViewById(R.id.btnFavorite)
        val btnCallOwner: com.google.android.material.button.MaterialButton = itemView.findViewById(R.id.btnCallOwner)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): BookViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_book, parent, false)
        return BookViewHolder(view)
    }

    override fun onBindViewHolder(holder: BookViewHolder, position: Int) {
        val book = books[position]
        
        holder.coverImage.setImageResource(book.coverImageRes)
        holder.titleText.text = book.title
        holder.authorText.text = book.author
        holder.genreText.text = book.genre
        holder.ratingText.text = "★ ${book.rating}"
        holder.priceText.text = book.price
        
        holder.cardView.setOnClickListener { onBookClick(book) }
        holder.btnAcquire.setOnClickListener { onAcquireClick(book) }
        holder.btnFavorite.setOnClickListener { onFavoriteClick(book) }
        holder.btnCallOwner.setOnClickListener { onCallOwnerClick(book) }
    }

    override fun getItemCount() = books.size

    fun updateData(newBooks: List<Book>) {
        books = newBooks
        notifyDataSetChanged()
    }
}

