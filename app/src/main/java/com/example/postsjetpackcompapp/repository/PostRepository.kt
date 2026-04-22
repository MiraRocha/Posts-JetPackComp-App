package com.example.postsjetpackcompapp.repository

import com.example.postsjetpackcompapp.retrofit.ApiService
import com.example.postsjetpackcompapp.retrofit.Post
import javax.inject.Inject

class PostRepository @Inject constructor( private val apiService: ApiService) {

    suspend fun getPost() : List<Post> {
        return apiService.getPosts()
    }

}