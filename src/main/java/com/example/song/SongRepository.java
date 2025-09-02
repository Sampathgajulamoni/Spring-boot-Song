// Write your code here

package com.example.song;

import java.util.*;

import com.example.song.Song;

public interface SongRepository{

    ArrayList<Song> getSongs();

    Song AddSongs(Song song);

    Song getSongById(int songId);

    Song UpdateSongbyId(int songId,Song song);

    void DeleteSongbyId(int songId);
}