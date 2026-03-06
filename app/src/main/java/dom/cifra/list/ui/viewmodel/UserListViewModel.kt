package dom.cifra.list.ui.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dom.cifra.list.data.model.User
import dom.cifra.list.data.network.ApiService
import dagger.hilt.android.lifecycle.HiltViewModel
import jakarta.inject.Inject
import kotlinx.coroutines.async
import kotlinx.coroutines.launch

@HiltViewModel
class UserListViewModel @Inject constructor(private val api: ApiService) : ViewModel() {

    var users by mutableStateOf(emptyList<User>())
    var isLoading by mutableStateOf(false)

    fun setResources() {

        viewModelScope.launch {
            isLoading = true
            try {
                val usersDeferred = async { api.getUsers() }
                val imagesDeferred = async { api.getUserImages() }

                val userList = usersDeferred.await()
                val imageList = imagesDeferred.await().images ?: emptyList()

                users = userList.mapIndexed { index, user ->
                    User(
                        id = user.id,
                        name = user.name,
                        username = user.username,
                        email = user.email,
                        imageUrl = imageList.getOrNull(index) ?: ""
                    )
                }

            } catch (e: Exception) {

            } finally {
                isLoading = false
            }
        }

    }
}
