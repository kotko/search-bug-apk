package me.kotko.searchbugapk.searchscripts;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.Node;
import com.github.javaparser.ast.body.*;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.modules.ModuleDeclaration;
import com.github.javaparser.ast.stmt.LocalClassDeclarationStmt;
import com.github.javaparser.ast.type.ClassOrInterfaceType;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.github.javaparser.metamodel.ObjectCreationExprMetaModel;
import com.github.javaparser.resolution.MethodUsage;
import com.github.javaparser.symbolsolver.javaparsermodel.contexts.MethodCallExprContext;
import me.kotko.searchbugapk.support.*;

import javax.management.RuntimeErrorException;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

public class SearchProvidersBug {
    Boolean parentSearch = true;
    String SearchFunc = "openFile";
    ArrayList<String> CallMethods = new ArrayList<String>();
//    public String MD5(String md5) {
//        try {
//            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
//            byte[] array = md.digest(md5.getBytes());
//            StringBuffer sb = new StringBuffer();
//            for (int i = 0; i < array.length; ++i) {
//                sb.append(Integer.toHexString((array[i] & 0xFF) | 0x100).substring(1,3));
//            }
//            return sb.toString();
//        } catch (java.security.NoSuchAlgorithmException e) {
//        }
//        return null;
//    }
    public void SetOptionsSearch() {
        this.CallMethods.add("call");
        this.CallMethods.add("query");
        this.CallMethods.add("insert");
        this.CallMethods.add("update");
        this.CallMethods.add("openFile");
//        this.CallMethods.add("openAssetFile");
//        this.CallMethods.add("openAssetFileDescriptor");
//        this.CallMethods.add("openFileDescriptor");
//        this.CallMethods.add("openOutputStream");
//        this.CallMethods.add("openInputStream");
//        this.CallMethods.add("openTypedAssetFileDescriptor");
//        this.CallMethods.add("openTypedAssetFile");
    }
    public SearchProvidersBug(File projectDir, String id_app, ArrayList ActivityList) {
        SetOptionsSearch();
//        String textCheck =
//        if(!ActivityList.isEmpty()){
//            String text = "<ul>";
//
//            String text1 = MD5(text.join("\n", ActivityList));
//
//            for (int counter = 0; counter < ActivityList.size(); counter++){
//                text += "<li>"+ActivityList.get(counter)+"</li>";
//            }
//            text += "</ul>";
//            String text1s = SearchBug.MD5(text);
//            if (!SaveProvidersBug.existInFile(text1)) {
//                try {
////                    new SaveProvidersBug(text1s, text1s, text, "", "path", id_app, "", "");
//                    new SaveReportBug("content", text1, text, "", "", id_app, "", "");
//                } catch (IOException e) {
////                e.printStackTrace();
//                }
//            }
//        }

        File searchDir = projectDir;
//        System.out.println(ActivityList);
        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {


                if(ActivityList.contains(path)) {

                    try {
                        new VoidVisitorAdapter<Object>() {
                            @Override
                            public void visit(MethodDeclaration n, Object arg) {
//                            public void visit(MethodCallExpr n, Object arg) {
                                super.visit(n, arg);
//                                if(n.getNameAsString().equals(SearchFunc)){
                                    if(CallMethods.contains(n.getNameAsString())){
//                                if(n.getNameAsString().equals("openFile")){
                                    String foundtext = n.toString();
                                    WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                    String CurrentActivity = WorkActivity.GetCurrentActivity();
                                    String CurrentActivityName = WorkActivity.GetCurrentActivityName();
                                    String ParentActivity = "";

                                    String ActivityName = path;
                                    if(ActivityName.startsWith(".")){
                                        ActivityName = ActivityName.substring(1);
                                        ActivityName = id_app+"."+ActivityName;
                                    }
                                    ActivityName = ActivityName.replace(".", "/");
                                    String text = path + " >>> " + "<b>Function "+n.getNameAsString()+":</b> <span style=\"user-select: all;\" class=\"text-danger\">" +ActivityName + "</span>";
                                    String text1 = SearchBug.MD5(text);
                                    String content = "";
//                                    if(n.getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNodeForChildren().toString().equals("")){
//                                        content = n.getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNodeForChildren().toString();
//                                    }else{
//                                        content = n.getParentNode().get().getParentNodeForChildren().toString();
//                                    }
                                    if (!SaveReportBug.existInFile(text1)) {
                                        try {
                                            new SaveReportBug(content, text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
                                        } catch (IOException e) {
                                            //                                                e.printStackTrace();
                                        }
                                    }
                                }
                            }
                        }.visit(StaticJavaParser.parse(file), null);
                    } catch (IllegalStateException | ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
                        if(e.toString().matches("com\\.github\\.javaparser\\.ParseProblemException.*")){
                            System.out.println(path);
                            e.printStackTrace();
                        }
                    }
                }



            if(parentSearch){
                if(ActivityList.contains(path)) {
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
                                                    public void visit(MethodDeclaration n, Object arg) {
//                                            public void visit(MethodCallExpr n, Object arg) {
                                                super.visit(n, arg);
//                                                        if(n.getTypeAsString().equals("FileOutputStream")){
                                                if(CallMethods.contains(n.getNameAsString()) && !CurrentActivityFile.matches("/sources/androidx/core/content/FileProvider\\.java")){
//                                                if(n.getNameAsString().equals("openFile") && !CurrentActivityFile.matches("/sources/androidx/core/content/FileProvider\\.java")){
                                                    String foundtext = n.toString();
                                                    WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                                    String CurrentActivity = WorkActivity.GetCurrentActivity();
                                                    String CurrentActivityName = WorkActivity.GetCurrentActivityName();
                                                    String ParentActivity = "";
                                                    String content = "";
//                                                    if(n.getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNodeForChildren().toString().equals("")){
//                                                        content = n.getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNodeForChildren().toString();
//                                                    }else{
//                                                        content = n.getParentNode().get().getParentNodeForChildren().toString();
//                                                    }
                                                    String ActivityName = path;
                                                    if(ActivityName.startsWith(".")){
                                                        ActivityName = ActivityName.substring(1);
                                                        ActivityName = id_app+"."+ActivityName;
                                                    }
                                                    ActivityName = ActivityName.replace(".", "/");
                                                    String text = path + " >>> " + "<b>(child) Function "+n.getNameAsString()+":</b> <span style=\"user-select: all;\" class=\"text-danger\">" +CurrentActivityFile + "</span>";
                                                    String text1 = SearchBug.MD5(text);
                                                    if (!SaveReportBug.existInFile(text1)) {
                                                        try {
                                                            new SaveReportBug(content, text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
                                                        } catch (IOException e) {
                                                            //                                                e.printStackTrace();
                                                        }
                                                    }
                                                }

                                            }
                                        }.visit(StaticJavaParser.parse(currentFile), null);

                                    } catch (FileNotFoundException | StackOverflowError | ClassCastException | ParseProblemException | IndexOutOfBoundsException e) {
                                        if(e.toString().matches("com\\.github\\.javaparser\\.ParseProblemException.*")){
                                            System.out.println(currentFile);
                                            e.printStackTrace();
                                        }
                                    }
                                }

                            } catch (ClassCastException | ParseProblemException | StackOverflowError | IndexOutOfBoundsException e) {
//                                        e.printStackTrace();

                            }

                        }

                    }
                }



            }

        }).explore(searchDir);

    }
}
