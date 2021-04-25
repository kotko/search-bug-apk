package me.kotko.searchbugapk.searchscripts.v2;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.body.CallableDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.ast.type.ClassOrInterfaceType;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.sun.tools.sjavac.ProblemException;
import me.kotko.searchbugapk.support.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.rmi.server.ExportException;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

//не ищет если активити указана стринг

public class SearchIntentBug {
    Boolean parentSearch = false;
    Boolean allFiles = true;
    Boolean nextLevel = true;
    ArrayList<String> CallMethods = new ArrayList<String>();
    ArrayList<String> CallClass = new ArrayList<String>();
    String excludeFields;
    String  AcceptFields;
    ArrayList<String> NextLevelList = new ArrayList<String>();



    public void SetOptionsSearch(){
        this.CallMethods.add("getParcelable");
        this.CallMethods.add("getParcelableExtra");

//        this.CallMethods.add("Class");
//        this.CallMethods.add("Object");
//        this.CallMethods.add("Intent");

//        this.AcceptFields = ".*thumb.*|.*STREAM.*|.*photo.*|.*upload.*|.*img.*|.*download.*|.*thumbnail.*|.*avatar.*|.*back.*|.*text.*|.*json.*|.*data.*|.*host.*|.*server.*|.*window.*|.*redirect.*|.*site.*|.*suite.*|.*landing.*|.*html.*|.*page.*|.*content.*|.*adress.*|.*http.*|.*img.*|.*uri.*|.*webview.*|.*web.*|.*browser.*|.*link.*|.*deeplink.*|.*url.*|.*path.*|.*file.*|.*intent.*|.*next.*|.*image.*|.*src.*";
        this.AcceptFields = ".*"; //temporarily
        this.CallClass.add("Intent");
        this.CallClass.add("Object");
        this.CallClass.add("Class");
    }

    public SearchIntentBug(File projectDir, String id_app, ArrayList ActivityList, String desc){
        SetOptionsSearch();
        try{
            SaveReportBug.addRow("<div class=\"rowing\">");
            new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {
                try {
//                if(allFiles && (path.equals("/sources/p022g/p446t/w1/Navigator.java") || path.equals("/sources/com/vk/core/fragments/FragmentEntry.java"))){ //&& (path.equals("/sources/p022g/p446t/w1/Navigator.java") || path.equals("/sources/com/vk/core/fragments/FragmentEntry.java"))
                    if(ActivityList.contains(path)){ //&& (path.equals("/sources/p022g/p446t/w1/Navigator.java") || path.equals("/sources/com/vk/core/fragments/FragmentEntry.java"))
                        try {
                            new VoidVisitorAdapter<Object>() {
                                @Override
                                public void visit(MethodDeclaration nn, Object arg) {
                                    super.visit(nn, arg);
                                    String MethodName = nn.getName().toString();
                                    try {
                                        new VoidVisitorAdapter<Object>() {
                                            @Override
                                            public void visit(MethodCallExpr n, Object arg) {
                                                super.visit(n, arg);
                                                if (CallMethods.contains(n.getNameAsString())) {
                                                        WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                                        String CurrentActivity = WorkActivity.GetCurrentActivity();
                                                        String CurrentActivityName = WorkActivity.GetCurrentActivityName();
                                                        String ParentActivity = "";
                                                        String block = n.toString();
                                                        String text1 = SearchBug.MD5(path + block);
                                                        String text = path + " >>> " + block;
                                                        String content = nn.toString();
                                                        if (!SaveReportBug.existInFile(text1) && !block.equals("")) {
                                                            try {
                                                                SaveReportBug.addRow("<div class=\"rowing__block\">");
                                                                SaveReportBug.addText(id_app, desc);
                                                                new SaveReportBug(content, text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
                                                                SaveReportBug.addRow("</div>");
                                                            } catch (IOException e) {
                                                            }
                                                        }
//                                                    }
                                                }
                                            }
                                        }.visit(StaticJavaParser.parseMethodDeclaration(nn.toString()), null);
                                    }catch (ParseProblemException e){
                                    }
                                }
                            }.visit(StaticJavaParser.parse(file), null);
                        } catch (IllegalStateException | ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
                        }

                        if(nextLevel){
                            SearchInNextLevel NextLevel = new SearchInNextLevel(projectDir, path, id_app, ActivityList);
                            ArrayList list = NextLevel.getFilesList();
                            if (!list.isEmpty()) {
                                String CurrentFilepath = path;
                                for (int i = 0; i <= list.size(); i++) {
                                    try {
                                        if (!list.get(i).toString().isEmpty()) {
                                            String CurrentActivityFile = list.get(i).toString();
                                            File currentFile = new File(projectDir + list.get(i).toString());
                                            try {
                                                new VoidVisitorAdapter<Object>() {
                                                    @Override
                                                    public void visit(MethodDeclaration nn, Object arg) {
                                                        super.visit(nn, arg);
                                                        String MethodName = nn.getName().toString();
                                                        try {
                                                            new VoidVisitorAdapter<Object>() {
                                                                @Override
                                                                public void visit(MethodCallExpr n, Object arg) {
                                                                    super.visit(n, arg);
                                                                    if (CallMethods.contains(n.getNameAsString())) {
//                                                                        if(n.getParentNode().get().getChildNodes() != null && CallClass.contains(n.getParentNode().get().getChildNodes().get(0))) {
                                                                            WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, CurrentActivityFile);
                                                                            String CurrentActivity = WorkActivity.GetCurrentActivity();
                                                                            String CurrentActivityName = WorkActivity.GetCurrentActivityName();
                                                                            String ParentActivity = CurrentFilepath.replace(".java", "").replace("/", ".").replace(".sources.", "");
                                                                            String block = n.toString();
                                                                            String text1 = SearchBug.MD5(CurrentActivityFile + block);
                                                                            String text = CurrentActivityFile + " >>> " + block;
                                                                            String content = nn.toString();
                                                                            if (!SaveReportBug.existInFile(text1) && !block.equals("")) {
                                                                                try {
                                                                                    SaveReportBug.addRow("<div class=\"rowing__block\">");
                                                                                    SaveReportBug.addText(id_app, desc);
                                                                                    new SaveReportBug(content, text1, text, CurrentActivity, CurrentActivityFile, id_app, CurrentActivityName, ParentActivity);
                                                                                    SaveReportBug.addRow("</div>");
                                                                                } catch (IOException e) {
                                                                                }
                                                                            }
//                                                                        }
                                                                    }
                                                                }
                                                            }.visit(StaticJavaParser.parseBlock(nn.toString()), null);
                                                        }catch (ParseProblemException e){
                                                        }
                                                    }
                                                }.visit(StaticJavaParser.parse(currentFile), null);
                                            } catch (IllegalStateException | ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
                                            }
                                        }
                                    } catch (ClassCastException | ParseProblemException | StackOverflowError | IndexOutOfBoundsException e) {
                                    }
                                }
                            }
                        }
                    }
                }catch (NullPointerException e){
                }
            }).explore(projectDir);
            SaveReportBug.addRow("</div>");
        }catch (Exception e){
        }
    }
}
