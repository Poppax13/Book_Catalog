package isim.ia2td3.tp3_2

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import isim.ia2td3.tp3_2.databinding.FragmentCatalogBinding

class CatalogFragment : Fragment() {

    private var _binding: FragmentCatalogBinding? = null
    private val binding get() = _binding!!
    private lateinit var adapter: BookAdapter
    private var allBooks: List<Book> = emptyList()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCatalogBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        allBooks = getSampleBooks()
        
        adapter = BookAdapter(
            books = allBooks,
            onBookClick = { book ->
                val action = CatalogFragmentDirections.actionCatalogFragmentToBookDetailsFragment(book)
                findNavController().navigate(action)
            },
            onAcquireClick = { book ->
                Toast.makeText(context, "Acquired: ${book.title}", Toast.LENGTH_SHORT).show()
            },
            onFavoriteClick = { book ->
                Toast.makeText(context, "Added to Favorites: ${book.title}", Toast.LENGTH_SHORT).show()
            },
            onCallOwnerClick = { book ->
                val intent = android.content.Intent(android.content.Intent.ACTION_DIAL).apply {
                    data = android.net.Uri.parse("tel:${book.ownerPhoneNumber}")
                }
                startActivity(intent)
            }
        )

        binding.booksRecyclerView.adapter = adapter

        setupSearch()
    }

    private fun setupSearch() {
        binding.searchView.setOnQueryTextListener(object : androidx.appcompat.widget.SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                return false
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                filterBooks(newText)
                return true
            }
        })
    }

    private fun filterBooks(query: String?) {
        val filteredList = if (query.isNullOrEmpty()) {
            allBooks
        } else {
            allBooks.filter { book ->
                book.title.contains(query, ignoreCase = true) ||
                book.author.contains(query, ignoreCase = true)
            }
        }
        adapter.updateData(filteredList)
    }

    private fun getSampleBooks(): List<Book> {
        return listOf(
            Book(1, "The Great Gatsby", "F. Scott Fitzgerald", "A classic American novel set in the Jazz Age.", R.drawable.book_cover_1, "Fiction", 4.5f, "$12.99", "5550101"),
            Book(2, "To Kill a Mockingbird", "Harper Lee", "A gripping tale of racial injustice and childhood innocence.", R.drawable.book_cover_2, "Fiction", 4.8f, "$14.99", "5550102"),
            Book(3, "1984", "George Orwell", "A dystopian novel about totalitarianism and surveillance.", R.drawable.book_cover_3, "Sci-Fi", 4.7f, "$13.99", "5550103"),
            Book(4, "Pride and Prejudice", "Jane Austen", "A romantic novel about Elizabeth Bennet and Mr. Darcy.", R.drawable.book_cover_4, "Romance", 4.6f, "$11.99", "5550104"),
            Book(5, "The Catcher in the Rye", "J.D. Salinger", "A story of teenage rebellion and alienation.", R.drawable.book_cover_5, "Fiction", 4.3f, "$10.99", "5550105"),
            Book(6, "Harry Potter", "J.K. Rowling", "The first book in the magical Harry Potter series.", R.drawable.book_cover_6, "Fantasy", 4.9f, "$15.99", "5550106"),
            Book(7, "The Hobbit", "J.R.R. Tolkien", "A fantasy novel about the quest of Bilbo Baggins.", R.drawable.book_cover_7, "Fantasy", 4.8f, "$14.50", "5550107"),
            Book(8, "Fahrenheit 451", "Ray Bradbury", "A dystopian novel about a future where books are outlawed.", R.drawable.book_cover_10, "Sci-Fi", 4.4f, "$11.50", "5550108"),
            Book(9, "Moby Dick", "Herman Melville", "The narrative of the sailor Ishmael and the obsession of Captain Ahab.", R.drawable.book_cover_8, "Adventure", 4.1f, "$13.00", "5550109"),
            Book(10, "War and Peace", "Leo Tolstoy", "A literary work mixed with chapters on history and philosophy.", R.drawable.book_cover_9, "Historical", 4.6f, "$16.99", "5550110")
        )
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

