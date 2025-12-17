package com.fileanalyzer;

import com.fileanalyzer.BuildingRecord;
import java.util.List;

public interface FileParser {
    List<BuildingRecord> parse(String filePath);
}
