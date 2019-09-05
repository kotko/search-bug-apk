package me.tomassetti.examples;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.google.common.base.Strings;
import me.tomassetti.support.DirExplorer;

import java.io.File;

import java.io.IOException;

public class MethodCallsExample {

    public static void listMethodCalls(File projectDir) {
        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {
            System.out.println(path);
            System.out.println(Strings.repeat("=", path.length()));


//            CompilationUnit compilationUnit = StaticJavaParser.parse("class A { }");
//            Optional<ClassOrInterfaceDeclaration> classA = compilationUnit.getClassByName("A");

//            CompilationUnit compilationUnit = StaticJavaParser.parse("class A { }");
//            Optional<ClassOrInterfaceDeclaration> classA = compilationUnit.getClassByName("A");



                new VoidVisitorAdapter<Object>() {
                    @Override
                    public void visit(ClassOrInterfaceDeclaration n, Object arg) {
                        super.visit(n, arg);
                        System.out.println(" * " + n.getName());
                    }
                };
                System.out.println(); // empty line






        }).explore(projectDir);
    }

    public static void main(String[] args) {
        File projectDir = new File("/Users/kot0x1/Documents/hackerone/sources/com.zhiliaoapp.musically");
        listMethodCalls(projectDir);
    }
}

