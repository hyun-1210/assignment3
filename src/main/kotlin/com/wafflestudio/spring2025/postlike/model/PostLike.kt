package com.wafflestudio.spring2025.postlike.model

import org.springframework.data.annotation.Id
import org.springframework.data.relational.core.mapping.Table

@Table("post_likes")
class PostLike(
    @Id
    var id: Long? = null,
    var userId: Long,
    var postId: Long,
)
