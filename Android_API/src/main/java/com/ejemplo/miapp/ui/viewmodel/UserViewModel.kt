import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.launch

class UserViewModel : ViewModel() {
    private val repository = UserRepository()
    
    private val _users = MutableLiveData<List<User>>()
    val users: LiveData<List<User>> get() = _users
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> get() = _isLoading
    
    private val _error = MutableLiveData<String>()
    val error: LiveData<String> get() = _error
    
    fun fetchUsers() {
        _isLoading.value = true
        viewModelScope.launch {
            when (val result = repository.getUsers()) {
                is Result.Success -> {
                    _users.value = result.data
                    _error.value = ""
                }
                is Result.Failure -> {
                    _error.value = result.exception.message
                }
            }
            _isLoading.value = false
        }
    }
}

// Clase auxiliar para manejar resultados
sealed class Result<out T> {
    data class Success<out T>(val data: T) : Result<T>()
    data class Failure(val exception: Exception) : Result<Nothing>()
}