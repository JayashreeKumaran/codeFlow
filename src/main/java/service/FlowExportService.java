package service;

import java.io.File;
import java.util.List;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

import model.FlowClass;
import model.FlowProject;
import parser.CodeParser;

public class FlowExportService {

    private final CodeParser parser = new CodeParser();
    private final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    public String exportToJson(File javaFile) throws Exception {

        List<FlowClass> classes = parser.parse(javaFile);
        FlowProject project = new FlowProject(classes);

        return gson.toJson(project);
    }
}
