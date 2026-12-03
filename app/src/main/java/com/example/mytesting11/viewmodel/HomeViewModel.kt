package com.example.mytesting11.viewmodel

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mytesting11.modeldata.DataSiswa
import com.example.mytesting11.repositori.RepositoryDataSiswa
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

sealed interface StatusUiSiswa {

    data class Success(
        val siswa: List<DataSiswa> = listOf()
    ) : StatusUiSiswa

    object Error : StatusUiSiswa

    object Loading : StatusUiSiswa
}

class HomeViewModel(
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    var listSiswa: StatusUiSiswa by mutableStateOf(
        StatusUiSiswa.Loading
    )
        private set

    init {
        loadSiswa()
    }

    fun loadSiswa() {
        viewModelScope.launch {

            listSiswa = StatusUiSiswa.Loading

            listSiswa = try {

                val data = repositoryDataSiswa.getDataSiswa()

                Log.d(
                    "API_SISWA",
                    "Berhasil mengambil ${data.size} data"
                )

                StatusUiSiswa.Success(data)

            } catch (e: CancellationException) {

                throw e

            } catch (e: IOException) {

                Log.e("API_SISWA", "Error koneksi", e)

                StatusUiSiswa.Error

            } catch (e: HttpException) {

                Log.e(
                    "API_SISWA",
                    "HTTP Error: ${e.code()}",
                    e
                )

                StatusUiSiswa.Error

            } catch (e: Exception) {

                Log.e("API_SISWA", "Error lainnya", e)

                StatusUiSiswa.Error
            }
        }
    }
}