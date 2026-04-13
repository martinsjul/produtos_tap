package julia.com.music.controllers;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.ArrayList;
import java.util.List;
import julia.com.music.models.Music;

@RestController
@RequestMapping("/musics")
public class MusicController {

    private ArrayList<Music> musics = new ArrayList<>();

    public MusicController() {
        Music m1 = new Music(1L, "Lua Cheia", "O terno", "Melhor do que parece", "Rock", 2016);
        Music m2 = new Music(2L, "Blinding Lights");
        m2.setArtist("The Weeknd");
        m2.setAlbum("After Hours");
        m2.setGenre("Pop");
        m2.setYear(2020);

        Music m3 = new Music();
        m3.setId(3L);
        m3.setName("Shape of You");
        m3.setArtist("Ed Sheeran");
        m3.setGenre("Pop");
        m3.setYear(2017);

        musics.add(m1);
        musics.add(m2);
        musics.add(m3);

    }

    @GetMapping
    public List<Music> getMusics() {
        return musics;
    }

    @GetMapping("/{id}")
    public Music getMusicById(@PathVariable long id) {
        for (Music m : musics) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    @PostMapping
    public Music createMusic(@RequestBody Music music) {
        musics.add(music);
        return music;
    }

    @PutMapping("/{id}")
    public Music updateMusic(@PathVariable long id, @RequestBody Music updatedMusic) {
        for (Music m : musics) {
            if (m.getId() == id) {
                m.setName(updatedMusic.getName());
                m.setArtist(updatedMusic.getArtist());
                m.setGenre(updatedMusic.getGenre());
                m.setAlbum(updatedMusic.getAlbum());
                m.setYear(updatedMusic.getYear());
                return m;
            }
        }
        return null;

    }

    @DeleteMapping("/{id}")
    public String deleteMusic(@PathVariable long id) {
        for (Music m : musics) {
            if (m.getId() == id) {
                musics.remove(m);
                return "Música com id " + id + " removida com sucesso!";
            }
        }
        return "Música com id " + id + " não encontrada.";
    }
}
