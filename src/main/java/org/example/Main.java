package org.example;

import org.example.dao.CategoryDao;
import org.example.dao.SongDao;
import org.example.db.DatabaseInitializer;
import org.example.model.Category;
import org.example.model.Song;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        DatabaseInitializer initializer = new DatabaseInitializer();
        initializer.createTableIfNeeded();

        // CategoryDao categoryDao = new CategoryDao();

        // Test categories
        // int rockId = categoryDao.create(new Category(1, "Rock"));
        // int popId = categoryDao.create(new Category(2, "Pop"));

        SongDao songDao = new SongDao();

        // int song1Id = songDao.create(new Song("Last Friday Night", 2, "Katy Perry"));
        // int song2Id = songDao.create(new Song("I Was Made For Loving You", 1, "KISS"));

        List<Song> listOfSongsWithCategory = songDao.findAllWithCategory();
        for (int i = 0; i < listOfSongsWithCategory.size(); i++) {
            System.out.println(listOfSongsWithCategory.get(i)); // shows id=0 cuz im not returning ids
        }
        System.out.println();
        List<Song> songsWithCategoryRock = songDao.findByCategoryId(1);
        for (Song songs: songsWithCategoryRock){
            System.out.println(songs);
        }
        System.out.println();

        //int song3Id = songDao.create(new Song("Good Evening", 2, "Emka"));
        SongDao.updateTitle(4, "Good Hello Bye");

        SongDao.deleteById(5);

    }
}
