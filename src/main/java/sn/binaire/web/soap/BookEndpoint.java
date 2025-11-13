package sn.binaire.web.soap;

import java.util.List;
import java.util.Optional;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;
import sn.binaire.domain.*;
import sn.binaire.repository.BookRepository;

@Endpoint
public class BookEndpoint {
    /*private static final String NAMESPACE_URI = "http://www.example.com/book";

    private final BookRepository bookRepository;

    public BookEndpoint(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    *//* Récupère un livre par ID *//*
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getBookRequest")
    @ResponsePayload
    public GetBookResponse getBook(@RequestPayload GetBookRequest getBookRequest) {
        GetBookResponse getBookResponse = new GetBookResponse();
        Optional<Book> optionalBook = bookRepository.findById(getBookRequest.getId());
        optionalBook.ifPresent(getBookResponse::setBook);
        return getBookResponse;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getAllBooksRequest")
    @ResponsePayload
    public GetAllBooksResponse getAllBooks(@RequestPayload GetAllBooksResponse request) {
        GetAllBooksResponse response = new GetAllBooksResponse();
        List<Book> books = bookRepository.findAll();
        response.getBook().addAll(books);
        return response;
    }

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "createBookRequest")
    @ResponsePayload
    public CreateBookResponse createBook(@RequestPayload CreateBookRequest request) {
        CreateBookResponse response = new CreateBookResponse();

        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setAuthor(request.getAuthor());
        book.setYear(request.getPublicationYear());
        book.setPrice(request.getPrice());

        Book saved = bookRepository.save(book);
        response.setBook(saved);
        return response;
    }*/
}
