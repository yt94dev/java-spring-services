package org.example.repositories;

import org.example.models.Comment;
import org.springframework.stereotype.Component;

public interface CommentRepository {
    void storeComment(Comment comment);
}
