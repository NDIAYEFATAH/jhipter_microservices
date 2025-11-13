package sn.binaire.web.graphql;

import java.util.List;
import java.util.Optional;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import sn.binaire.domain.Book;
import sn.binaire.repository.BookRepository;

@Controller
public class BookGraphQLController {

    private final BookRepository bookRepository;

    public BookGraphQLController(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @QueryMapping
    public List<Book> books() {
        return bookRepository.findAll();
    }

    @QueryMapping
    public Optional<Book> book(@Argument Long id) {
        return bookRepository.findById(id);
    }

    @MutationMapping
    public Book createBook(@Argument BookInput input) {
        Book book = new Book();
        book.setTitle(input.title());
        book.setAuthor(input.author());
        book.setYear(input.year());
        book.setPrice(input.price());
        return bookRepository.save(book);
    }
}
