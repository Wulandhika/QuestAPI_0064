package com.example.mytesting11.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mytesting11.modeldata.DataSiswa
import com.example.mytesting11.repositori.RepositoryDataSiswa
import com.example.mytesting11.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.launch
import java.io.IOException
import retrofit2.HttpException

sealed interface StatusUIDetail {

    data class Success(
        val statusiswa: DataSiswa
    ) : StatusUIDetail

    object Error : StatusUIDetail

    object Loading : StatusUIDetail
}

class DetailViewModel(
    savedStateHandle: SavedStateHandle,
    private val repositoryDataSiswa: RepositoryDataSiswa
) : ViewModel() {

    private val idSiswa: Int =
        checkNotNull(
            savedStateHandle[DestinasiDetail.itemIdArg]
        )

    var statusUIDetail: StatusUIDetail by mutableStateOf(
        StatusUIDetail.Loading
    )
        private set

    fun getSatuSiswa() {

        viewModelScope.launch {

            statusUIDetail = StatusUIDetail.Loading

            statusUIDetail = try {

                StatusUIDetail.Success(
                    statusiswa =
                        repositoryDataSiswa.getSatuSiswa(idSiswa)
                )

            } catch (e: IOException) {

                StatusUIDetail.Error

            } catch (e: HttpException) {

                StatusUIDetail.Error
            }
        }
    }

    suspend fun hapusSatuSiswa(): Boolean {

        return try {

            val response =
                repositoryDataSiswa.hapusSatuSiswa(idSiswa)

            if (response.isSuccessful) {

                println(
                    "Sukses Hapus Data: ${response.message()}"
                )

                true

            } else {

                println(
                    "Gagal Hapus Data: ${response.errorBody()?.string()}"
                )

                false
            }

        } catch (e: IOException) {

            println("Kesalahan koneksi: ${e.message}")

            false

        } catch (e: HttpException) {

            println("Kesalahan HTTP: ${e.message}")

            false
        }
    }
}