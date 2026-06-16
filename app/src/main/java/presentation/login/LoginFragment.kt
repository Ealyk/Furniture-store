package presentation.login

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.core.view.isVisible
import androidx.core.widget.doAfterTextChanged
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.furniturestore.R
import com.example.furniturestore.databinding.FragmentLoginBinding
import data.database.AppDataBase
import data.repository.UserRepositoryImpl
import domain.usecase.LoginUseCase
import kotlinx.coroutines.launch
import presentation.register.RegisterFragment
import kotlin.getValue

class LoginFragment : Fragment() {


    private var _binding: FragmentLoginBinding? = null
    private val binding get() = _binding!!
    private val repository by lazy {
        UserRepositoryImpl(
            AppDataBase
                .getInstance(requireContext())
                .userDao()
        )
    }
    private val loginUseCase by lazy {
        LoginUseCase(repository)
    }
    private val viewModel: LoginViewModel by viewModels {
        LoginViewModelFactory(loginUseCase)
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding =
            FragmentLoginBinding.inflate(
                inflater,
                container,
                false
            )

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnLogin.setOnClickListener {

            val login = binding.etLogin.text.toString()
            val password = binding.etPassword.text.toString()
            var isValid = true

            if (login.isBlank()) {
                binding.loginInputLayout.error = "Введите логин"
                isValid = false
            } else {
                binding.loginInputLayout.error = null
            }

            if (password.isBlank()) {
                binding.passwordInputLayout.error = "Введите пароль"
                isValid = false
            } else {
                binding.passwordInputLayout.error = null
            }

            if (!isValid) return@setOnClickListener

            viewModel.login(
                login = login,
                password = password
            )
        }

        binding.etLogin.doAfterTextChanged {
            binding.loginInputLayout.error = null
        }
        binding.etPassword.doAfterTextChanged {
            binding.passwordInputLayout.error = null
        }
        binding.tvRegister.setOnClickListener {
            parentFragmentManager
                .beginTransaction()
                .replace(
                    R.id.main,
                    RegisterFragment()
                )
                .addToBackStack(null)
                .commit()
        }

        observeState()

    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private fun observeState() {

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.state.collect { state ->
                    when(state) {
                        LoginState.Initial -> {
                            hideLoading()
                        }
                        LoginState.Loading -> {
                            binding.loginInputLayout.error = null
                            binding.passwordInputLayout.error = null
                            showLoading()
                        }
                        is LoginState.Success -> {

                            hideLoading()

                            Toast.makeText(
                                requireContext(),
                                "Добро пожаловать ${state.user.login}",
                                Toast.LENGTH_SHORT
                            ).show()

                        }
                        is LoginState.Error -> {

                            hideLoading()

                            binding.etPassword.setText("")
                            when(state.message) {

                                "Пользователь не найден" -> {

                                    binding.loginInputLayout.error = "Пользователь не найден"
                                    binding.passwordInputLayout.error = null
                                }

                                "Неверный пароль" -> {

                                    binding.loginInputLayout.error = null
                                    binding.passwordInputLayout.error = "Неверный пароль"
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    private fun showLoading() {
        binding.progressBar.isVisible = true
        binding.tvRegister.isVisible = false
        binding.btnLogin.isEnabled = false
    }
    private fun hideLoading() {
        binding.progressBar.isVisible = false
        binding.tvRegister.isVisible = true
        binding.btnLogin.isEnabled = true
    }

}