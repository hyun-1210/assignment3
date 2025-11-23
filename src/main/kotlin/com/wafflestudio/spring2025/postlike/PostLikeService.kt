package com.wafflestudio.spring2025.postlike.service

import com.wafflestudio.spring2025.post.repository.PostRepository
import com.wafflestudio.spring2025.postlike.dto.LikePostResponse
import com.wafflestudio.spring2025.postlike.dto.UnlikePostResponse
import com.wafflestudio.spring2025.postlike.model.PostLike
import com.wafflestudio.spring2025.postlike.repository.PostLikeRepository
import org.springframework.transaction.annotation.Transactional
import org.springframework.stereotype.Service

@Service
class PostLikeService(
    private val postLikeRepository: PostLikeRepository,
    private val postRepository: PostRepository,
) {

    fun likePost(userId: Long, postId: Long): LikePostResponse {
        if (!postRepository.existsById(postId)) {
            throw IllegalArgumentException("Post not found")
        }

        try {
            if (!postLikeRepository.existsByUserIdAndPostId(userId, postId)) {
                postLikeRepository.save(PostLike(userId = userId, postId = postId))
            }
        } catch (e: RuntimeException) {
        }

        val count = postLikeRepository.countByPostId(postId)
        return LikePostResponse(count)
    }

        @Transactional
        fun unlikePost(userId: Long, postId: Long): UnlikePostResponse {
            if (!postRepository.existsById(postId)) {
                throw IllegalArgumentException("Post not found")
            }

            if (postLikeRepository.existsByUserIdAndPostId(userId, postId)) {
                postLikeRepository.deleteByUserIdAndPostId(userId, postId)
            }

            val count = postLikeRepository.countByPostId(postId)
            return UnlikePostResponse(count)
        }
    }

