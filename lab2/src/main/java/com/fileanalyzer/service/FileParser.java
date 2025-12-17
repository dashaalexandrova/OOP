package com.fileanalyzer.service;

import com.fileanalyzer.model.BuildingRecord;
import java.util.List;

public interface FileParser {
    List<BuildingRecord> parse(String filePath);
}
