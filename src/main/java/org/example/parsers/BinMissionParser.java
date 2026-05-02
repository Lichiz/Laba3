package org.example.parsers;

import org.example.models.Mission;
import java.io.*;
import java.util.*;

public class BinMissionParser implements IMissionParser {
    @Override
    public Mission parse(File file) throws Exception {
        Mission mission = new Mission();
        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;

                String[] parts = line.split("\\|");
                if (parts.length < 2) continue;

                String key = parts[0].trim();
                String value = String.join(" | ", Arrays.copyOfRange(parts, 1, parts.length));

                if (key.equals("MISSION_CREATED")) {
                    String[] info = value.split(" \\| ");
                    mission.setId(info[0]);
                    if (info.length > 1) {
                        mission.setDate(info[1]);
                        if (info.length > 2) {
                            mission.setLocation(info[2]);
                        }
                    } else if (key.equals("MISSION_RESULT")) {
                        mission.setOutcome(value);
                    } else {
                        mission.getExtraFields().merge(key, value.toString(), (oldV, newV) -> oldV + " ; " + newV);
                    }
                }
            }
            return mission;
        }
    }
}