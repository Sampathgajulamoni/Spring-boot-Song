/*
 * You can use the following import statements
 * 
 * import org.springframework.web.bind.annotation.*;
 * import java.util.*;
 * 
 */

// Write your code here

package com.example.song;

import org.springframework.web.bind.annotation.*;
import java.util.*;

import com.example.song.SongService;

@RestController
public class SongController{

    SongService songservice = new SongService();

    @GetMapping("/songs")
    public ArrayList<Song> getSongs(){
        return songservice.getSongs();
    }

    @PostMapping("/songs")
    public Song AddSongs(@RequestBody Song song){
        return songservice.AddSongs(song);
    }

    @GetMapping("/songs/{songId}")
    public Song getSongById(@PathVariable("songId") int songId){
        return songservice.getSongById(songId);
    }

    @PutMapping("/songs/{songId}")
    public Song UpdateSongbyId(@PathVariable("songId") int songId, @RequestBody Song song){
        return songservice.UpdateSongbyId(songId,song);
    }


    @DeleteMapping("/songs/{songId}")
    public void DeleteSongbyId(@PathVariable  int songId){
        songservice.DeleteSongbyId(songId);
    }

}