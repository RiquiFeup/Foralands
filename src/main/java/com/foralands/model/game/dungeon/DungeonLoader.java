package com.foralands.model.game.dungeon;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.nio.file.Files;
import java.util.List;
import java.util.Random;
import com.foralands.model.game.elements.Monster;

public class DungeonLoader {

    private final Random rng = new Random();

    public Dungeon loadRandomDungeon() throws IOException {

        URL resourceUrl = getClass().getResource("/dungeons/");
        if (resourceUrl == null) {
            throw new IOException("Pasta /dungeons/ não encontrada!");
        }

        File folder;
        try {
            folder = new File(resourceUrl.toURI());
        } catch (java.net.URISyntaxException e) {
            folder = new File(resourceUrl.getPath());
        }
        File[] files = folder.listFiles((dir, name) -> name.endsWith(".dng"));

        if (files == null || files.length == 0) {
            throw new IOException("Nenhuma dungeon .dng encontrada em /dungeons/");
        }

        File chosen = files[rng.nextInt(files.length)];

        return ProcessFile(chosen);
    }

    public Dungeon ProcessFile(File file) throws IOException {
        List<String> lines = Files.readAllLines(file.toPath());

        int height = lines.size();
        int width = lines.stream().mapToInt(String::length).max().orElse(0);

        Dungeon dungeon = new Dungeon(width, height);

        for (int y = 0; y < height; y++) {
            String line = lines.get(y);

            for (int x = 0; x < line.length(); x++) {
                char c = line.charAt(x);

                switch (c) {
                    case '#': // parede
                        dungeon.addWall(x, y);
                        break;

                    case '.': // chão
                        dungeon.addFloor(x, y);
                        break;

                    case 'H':
                        dungeon.setHeroSpawn(x, y);
                        dungeon.addFloor(x, y);
                        break;

                    case 'C':
                        dungeon.addChest(x, y);
                        break;

                    case 'M':
                        dungeon.addMonster(new Monster(x, y,9));
                        dungeon.addFloor(x, y);
                        break;

                    default:
                        break;
                }
            }
        }

        return dungeon;
    }
}
