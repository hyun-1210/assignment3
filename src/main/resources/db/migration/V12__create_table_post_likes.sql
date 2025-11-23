CREATE TABLE IF NOT EXISTS post_likes
(
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    user_id BIGINT NOT NULL,
    post_id BIGINT NOT NULL,

    CONSTRAINT post_likes__fk__user_id FOREIGN KEY (user_id) REFERENCES users (id),
    CONSTRAINT post_likes__fk__post_id FOREIGN KEY (post_id) REFERENCES posts (id),

    UNIQUE KEY uq__post_likes__user_id__post_id (user_id, post_id)
    );
