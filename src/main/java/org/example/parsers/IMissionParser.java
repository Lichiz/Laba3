package org.example.parsers;

import org.example.models.Mission;
import java.io.File;

public interface IMissionParser {
    Mission parse(File file) throws Exception;
}