package features.presetation;

import features.domain.CharacterModel;
import features.domain.UseCaseAddCharacter;

public class ViewCharacters {

    public void añadirPersonaje (){
        CharacterModel CharactNew = new CharacterModel("2","Darth Vader", "45", "Sith", "Dark force");

        UseCaseAddCharacter UseCase= new UseCaseAddCharacter();

        UseCase.addCharacter(CharactNew);

    }

}