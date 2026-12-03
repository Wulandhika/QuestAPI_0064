package com.example.mytesting11.apiservice

import com.example.mytesting11.modeldata.DataSiswa
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ServiceApiSiswa {

    @GET("bacaTeman.php")
    suspend fun getSiswa(): List<DataSiswa>

    @POST("insertTM.php")
    suspend fun postSiswa(
        @Body dataSiswa: DataSiswa
    ): Response<Void>

    @GET(value = "bacaTeman.php/{id}")
    suspend fun getSatuSiswa(@Query(value = "id") id: Int): DataSiswa

    @PUT(value = "editTM.php/{id}")
    suspend fun editSatuSiswa(
        @Query(value = "id") id: Int,
        @Body dataSiswa: DataSiswa
    ): retrofit2.Response<DataSiswa> // bagian kanan terpotong di layar, kemungkinan Response<DataSiswa> atau Response<Void>

    @DELETE(value = "deleteTM.php/{id}")
    suspend fun hapusSatuSiswa(@Query(value = "id") id: Int): retrofit2.Response<Void>
}