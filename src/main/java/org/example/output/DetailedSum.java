package org.example.output;
import org.example.models.MissionEntity;

public class DetailedSum extends SumDecorator {
    private final MissionEntity mission;

    public DetailedSum(Sum sum, MissionEntity mission) {
        super(sum);
        this.mission = mission;
    }

    @Override
    public String printToString() {
        StringBuilder sb = new StringBuilder(super.printToString());
        sb.append("\n----------- ДЕТАЛИЗАЦИЯ -----------\n");

        if (mission.getCurse() != null) {
            sb.append("Проклятие: ").append(mission.getCurse().getName()).append("\n");
        }

        if (mission.getSorcerers() != null && !mission.getSorcerers().isEmpty()) {
            sb.append("Участники:\n");
            mission.getSorcerers().forEach(s -> sb.append(" - ").append(s.getName()).append("\n"));
        }

        if (mission.getExtraFields() != null && !mission.getExtraFields().isEmpty()) {
            sb.append("\n----------- ДОП. ПАРАМЕТРЫ -----------\n");
            mission.getExtraFields().forEach((k, v) -> sb.append(k).append(": ").append(v).append("\n"));
        }

        return sb.toString();
    }
}