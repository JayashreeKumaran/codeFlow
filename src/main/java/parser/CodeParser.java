package parser;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;

import model.FlowClass;
import model.FlowMethod;

public class CodeParser {

    public List<FlowClass> parse(File javaFile) throws Exception {

        List<FlowClass> result = new ArrayList<>();
        CompilationUnit cu = StaticJavaParser.parse(javaFile);
        
        for (ClassOrInterfaceDeclaration clazz : cu.findAll(ClassOrInterfaceDeclaration.class)) {
            FlowClass flowClass = new FlowClass(clazz.getNameAsString());
            for (MethodDeclaration method : clazz.getMethods()) {
                FlowMethod fm = new FlowMethod(method.getNameAsString(), null);
                flowClass.methods.add(fm);
            }
            result.add(flowClass);
        }

        return result;
    }
}
