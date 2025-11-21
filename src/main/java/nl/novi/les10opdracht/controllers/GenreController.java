package nl.novi.les10opdracht.controllers;

import nl.novi.les10opdracht.entities.Genre;
import nl.novi.les10opdracht.helpers.UrlHelper;
import nl.novi.les10opdracht.services.GenreService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;


//required annotations
@RestController                        //tells the API it must adhere to the REST principles
@RequestMapping("/genres")          //basic map path for all endpoints
public class GenreController {
    //create instance of the services so it can be used inside each @...Mapping
    private final GenreService genreService = new GenreService();

    //needed for using UrlHelper when returning Location Headers in the HTTP return to Postman
    private final UrlHelper urlHelper;

    public GenreController(UrlHelper urlHelper) {
        this.urlHelper = urlHelper;
    }


//    PostMapping without a LocationHeader
//    @PostMapping
//    public ResponseEntity<Genre> createGenre(@RequestBody Genre genre) {
//        var result = genreService.createGenre(genre);
//        return ResponseEntity.status(HttpStatus.CREATED).body(result);
//
//        //returns this in Postman inside Array because it is a List<>
//        //[
//        //    {
//        //        "description": "pop",
//        //        "id": 1,
//        //        "name": "Micheal Jackson"
//        //    }
//        //]
//    }


    //PostMapping with a LocationHeader
    @PostMapping
    public ResponseEntity<Genre> createGenre(@RequestBody Genre genre) {
        var result = genreService.createGenre(genre);

        // Build the Location header using UrlHelper
        URI location = urlHelper.getCurrentUrlWithId(result.getId());

        return ResponseEntity
                .created(location)   // sets Location header and a status 201
                .body(result);       // includes the body with data just added
    }


    @GetMapping
    public ResponseEntity<List<Genre>> getAllGenres() {
        var result = genreService.findAllGenres();

        //decide what to return, the found Genre or 'notFound'
        if (result == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result);

        //return when there is data
        //{
        //    "description": "pop",
        //        "id": 1,
        //        "name": "Micheal Jackson"
        //}

        //return without data
        //[]        just empty array
    }


    @GetMapping("/{id}")
    public ResponseEntity<Genre> getGenreById(@PathVariable Long id) {  //return as single item of Genre, not a List
        var result = genreService.findGenreById(id);

        //decide what to return, the found Genre or 'notFound'
        if (result == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result);

        //return from postman when id = 1
        //{
        //    "description": "pop",
        //        "id": 1,
        //        "name": "Micheal Jackson"
        //}

        //return from postman when id = 2
        //{
        //    "timestamp": "2025-11-21T13:08:08.397Z",
        //        "status": 500,
        //        "error": "Internal Server Error",
        //        "path": "/genres/2"
        //}
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Genre> deleteGenreById(@PathVariable Long id) {
        var result = genreService.deleteGenre(id);

        //create proper return
        if(result) {
            return ResponseEntity.noContent().build();
        }
        //result was false so id was not found
        return ResponseEntity.notFound().build();
    }


    @PutMapping("/{id}")
    public ResponseEntity<Genre> updateGenre(@PathVariable Long id, @RequestBody Genre genreInput) {
        var result = genreService.updateGenre(id, genreInput);

        //create proper return
        if (result == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(result);
    }
}
