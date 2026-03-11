package com.holopov.bookstoreapi.mapper;

import com.holopov.bookstoreapi.model.Book;
import com.holopov.bookstoreapi.dao.BookEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookToEntityMapper {
    BookEntity bookToBookEntity(Book book);
    Book bookEntityToBook(BookEntity bookEntity);
}
