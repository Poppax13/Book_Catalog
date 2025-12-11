package isim.ia2td3.tp3_2

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.navigation.fragment.findNavController
import isim.ia2td3.tp3_2.databinding.FragmentLoginBinding

/**
 * A simple [Fragment] subclass for user login.
 */
class LoginFragment : Fragment() {

    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLoginBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.loginButton.setOnClickListener {
            val email = binding.emailEditText.text?.toString()?.trim()
            val password = binding.passwordEditText.text?.toString()

            if (validateInput(email, password)) {
                // Navigate to catalog fragment on successful login
                findNavController().navigate(R.id.action_LoginFragment_to_CatalogFragment)
            }
        }
    }

    private fun validateInput(email: String?, password: String?): Boolean {
        if (email.isNullOrBlank()) {
            binding.emailInputLayout.error = getString(R.string.login_email_error)
            return false
        } else {
            binding.emailInputLayout.error = null
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.emailInputLayout.error = getString(R.string.login_email_invalid)
            return false
        } else {
            binding.emailInputLayout.error = null
        }

        if (password.isNullOrBlank()) {
            binding.passwordInputLayout.error = getString(R.string.login_password_error)
            return false
        } else {
            binding.passwordInputLayout.error = null
        }

        if (password.length < 6) {
            binding.passwordInputLayout.error = getString(R.string.login_password_length_error)
            return false
        } else {
            binding.passwordInputLayout.error = null
        }

        return true
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

