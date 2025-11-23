package com.wafflestudio.spring2025.postlike.repository

import com.wafflestudio.spring2025.postlike.model.PostLike
import org.springframework.data.repository.CrudRepository

interface PostLikeRepository : CrudRepository<PostLike, Long> {
    fun existsByUserIdAndPostId(
        userId: Long,
        postId: Long,
    ): Boolean

    fun deleteByUserIdAndPostId(
        userId: Long,
        postId: Long,
    )

    fun countByPostId(postId: Long): Long
}
