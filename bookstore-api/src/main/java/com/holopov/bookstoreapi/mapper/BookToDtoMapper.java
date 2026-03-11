package com.holopov.bookstoreapi.mapper;

import com.holopov.bookstoreapi.model.Book;
import com.holopov.bookstoreapi.model.BookRequest;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface BookToDtoMapper {
    Book AddBookRequestToBook(BookRequest bookRequest);
}
