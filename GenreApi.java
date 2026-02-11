import GenreDto.GenreDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


public interface GenreApi {

    @PostMapping
    private ResponseEntity<?> createGenre(@RequestBody

                                          GenreDto genreDto) {
        return null;
    }

    @GetMapping
    ResponseEntity<?> getAllGenres();

    @GetMapping("/{id}")
    ResponseEntity<?> getGenreById(@PathVariable Long id);

    @PatchMapping("/{id}")
    ResponseEntity<?> updateGenre(
            @PathVariable Long id,
            @RequestBody GenreDto genreDto
    );

    @DeleteMapping("/{id}")
    ResponseEntity<?> deleteGenre(@PathVariable Long id);
}