package org.example.output;
import org.example.models.MissionEntity;

public class SumModels implements Sum {
    protected MissionEntity mission;

    public SumModels(MissionEntity mission) {
        this.mission = mission;
    }

    @Override
    public String printToString() {
        return String.format(
                "----------- ОТЧЕТ ПО МИССИИ ------------\n" +
                        "ID в базе: %d\n" +
                        "Внешний ID: %s\n" +
                        "Локация: %s\n" +
                        "Результат: %s\n",
                mission.getInternalId(), mission.getExternalId(), mission.getLocation(), mission.getOutcome()
        );
    }
}