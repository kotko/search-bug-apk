package me.kotko.searchbugapk.searchscripts;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import me.kotko.searchbugapk.support.DirExplorer;
import me.kotko.searchbugapk.support.SaveReportBug;
import me.kotko.searchbugapk.support.WorkActivity;

import java.io.*;
import java.util.ArrayList;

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
            if(ActivityList.contains(path)) {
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
                                    String CurrentActivityName = WorkActivity.GetCurrentActivityName();

                                    if (WorkActivity.CheckExported()) {
                                        try {
                                            new SaveReportBug(n.toString(), CurrentActivity, path, id_app, CurrentActivityName);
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
            }
        }).explore(projectDir);
    }
}
