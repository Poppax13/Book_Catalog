package isim.ia2td3.tp3_2

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import isim.ia2td3.tp3_2.databinding.FragmentBookDetailsBinding

class BookDetailsFragment : Fragment() {

    private var _binding: FragmentBookDetailsBinding? = null
    private val binding get() = _binding!!
    private val args: BookDetailsFragmentArgs by navArgs()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentBookDetailsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val book = args.book

        binding.apply {
            detailCover.setImageResource(book.coverImageRes)
            detailTitle.text = book.title
            detailAuthor.text = book.author
            detailGenre.text = book.genre
            detailRating.rating = book.rating
            detailPrice.text = book.price
            detailDescription.text = book.description

            toolbar.setNavigationOnClickListener {
                findNavController().navigateUp()
            }

            btnAcquire.setOnClickListener {
                Toast.makeText(context, "Acquired ${book.title}!", Toast.LENGTH_SHORT).show()
            }

            btnFavorite.setOnClickListener {
                Toast.makeText(context, "Added ${book.title} to favorites!", Toast.LENGTH_SHORT).show()
            }

            btnCallOwner.setOnClickListener {
                val intent = Intent(Intent.ACTION_DIAL).apply {
                    data = Uri.parse("tel:${book.ownerPhoneNumber}")
                }
                startActivity(intent)
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
