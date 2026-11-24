package noorg.service;

import noorg.entities.Sequences;
import noorg.util.FileUtils;
import noorg.util.JsonUtils;

import java.io.IOException;
import java.util.Optional;

public class SequencesService {

    private static final String filePath = "sequences.json";

    public static synchronized int getNextUserSequence() {
        try {
            int nexSequence = Optional.ofNullable(JsonUtils.fromJson(FileUtils.readAllFile(filePath), Sequences.class))
                    .orElse(new Sequences(-1)).getUsersSequence() + 1;
            FileUtils.saveToFile(filePath, JsonUtils.toJson(new Sequences(nexSequence)));
            return nexSequence;
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

}
