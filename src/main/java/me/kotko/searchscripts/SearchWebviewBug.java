package me.kotko.searchscripts;

import com.github.javaparser.JavaParser;
import com.github.javaparser.ParseException;
import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.ImportDeclaration;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.google.common.base.Strings;
import com.sun.tools.javac.comp.Check;
import me.kotko.support.DirExplorer;
import me.kotko.support.SaveReportBug;
import me.kotko.support.WorkActivity;

import java.io.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import static me.kotko.examples.ListClassesExample.writeFile2;

public class SearchWebviewBug {

    ArrayList<String> CallMethods = new ArrayList<String>();
    String  AcceptFields;


    public void SetOptionsSearch(){
        this.CallMethods.add("getStringExtra");
        this.CallMethods.add("getQueryParameter");
        this.CallMethods.add("get");
        this.CallMethods.add("getString");

        this.AcceptFields = "data|host|server|window|redirect|site|suite|landing|html|page|content|adress|http|img|uri|webview|web|browser|link|deeplink|url|path|file|intent|next|image|src";
    }

    public SearchWebviewBug(File projectDir, String id_app, ArrayList ActivityList){
        SetOptionsSearch();

        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {

            try {
                new VoidVisitorAdapter<Object>() {
                    @Override
                    public void visit(MethodCallExpr n, Object arg) {
                        super.visit(n, arg);
                        if(CallMethods.contains(n.getNameAsString())){
                            String field = n.getArguments().get(0).toString();
                            if(field.matches(".*(?i)("+AcceptFields+").*")){
                                WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                String CurrentActivity = WorkActivity.GetCurrentActivity();

                                if (WorkActivity.CheckExported()) {
                                    try {
                                        new SaveReportBug(n.toString(), CurrentActivity, path, id_app);
                                    } catch (IOException e) {
                                        e.printStackTrace();
                                    }
                                }

                            }
                        }
                    }
                }.visit(StaticJavaParser.parse(file), null);

            } catch (ClassCastException | ParseProblemException | IndexOutOfBoundsException | IOException e) {
                new RuntimeException(e);

            }

        }).explore(projectDir);
    }
}
