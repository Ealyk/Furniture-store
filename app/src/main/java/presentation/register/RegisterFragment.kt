package presentation.register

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
import com.example.furniturestore.databinding.FragmentRegisterBinding
import data.database.AppDataBase
import data.repository.UserRepositoryImpl
import domain.usecase.RegisterUseCase
import kotlinx.coroutines.launch


class RegisterFragment : Fragment() {

    private var _binding: FragmentRegisterBinding? = null
    private val binding get() = _binding!!

    private val repository by lazy {
        UserRepositoryImpl(
            AppDataBase
                .getInstance(requireContext())
                .userDao()
        )
    }

    private val registerUseCase by lazy {
        RegisterUseCase(repository)
    }

    private val viewModel: RegisterViewModel by viewModels {
        RegisterViewModelFactory(registerUseCase)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        _binding =
            FragmentRegisterBinding.inflate(
                inflater,
                container,
                false
            )

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBackRegister.setOnClickListener {
            parentFragmentManager.popBackStack()
        }
        binding.btnRegister.setOnClickListener {

            val login = binding.etLogin.text.toString()
            val password = binding.etPassword.text.toString()
            val confirmPassword = binding.etConfirmPassword.text.toString()
            var isValid = true

            if (login.isBlank()) {

                binding.loginInputLayout.error = "Введите логин"
                isValid = false

            } else binding.loginInputLayout.error = null

            if (password.isBlank()) {

                binding.passwordInputLayout.error = "Введите пароль"
                isValid = false

            } else binding.passwordInputLayout.error = null

            if (confirmPassword.isBlank()) {

                binding.confirmPasswordInputLayout.error = "Подтвердите пароль"
                isValid = false

            } else binding.confirmPasswordInputLayout.error = null

            if (
                password.isNotBlank() &&
                confirmPassword.isNotBlank() &&
                password != confirmPassword
            ) {
                binding.confirmPasswordInputLayout.error = "Пароли не совпадают"
                isValid = false
            }
            if (!isValid) {
                return@setOnClickListener
            }
            viewModel.register(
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
        binding.etConfirmPassword.doAfterTextChanged {
            binding.confirmPasswordInputLayout.error = null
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
                        RegisterState.Initial -> {
                           hideLoading()
                        }
                        RegisterState.Loading -> {
                            binding.loginInputLayout.error = null
                            binding.passwordInputLayout.error = null
                            showLoading()
                        }
                        RegisterState.Success -> {
                            hideLoading()
                            Toast.makeText(
                                requireContext(),
                                "Регистрация успешна",
                                Toast.LENGTH_SHORT
                            ).show()
                            parentFragmentManager.popBackStack()
                        }
                        RegisterState.UserAlreadyExists -> {
                            hideLoading()
                            binding.loginInputLayout.error = "Пользователь уже существует"
                            binding.etPassword.setText("")
                            binding.etConfirmPassword.setText("")
                        }
                    }
                }
            }
        }
    }

    private fun showLoading() {
        binding.progressBar.isVisible = true
        binding.btnBackRegister.isEnabled = false
        binding.btnBackRegister.isVisible = false
        binding.btnRegister.isEnabled = false
    }
    private fun hideLoading() {
        binding.progressBar.isVisible = false
        binding.btnBackRegister.isVisible = true
        binding.btnBackRegister.isEnabled = true
        binding.btnRegister.isEnabled = true
    }

}