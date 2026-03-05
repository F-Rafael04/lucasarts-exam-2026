package features.domain;

import features.data.CharacterMemLocalDataSource;

public class UseCaseAddCharacter{


    public void addCharacter(CharacterModel character) {
        CharacterModel charac = new CharacterModel("1", "Luke", "20", "Jedai", "Jedais");

        CharacterMemLocalDataSource implement = new CharacterMemLocalDataSource();
        implement.add(character);

    }
}
