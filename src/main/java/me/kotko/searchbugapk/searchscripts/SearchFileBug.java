package me.kotko.searchbugapk.searchscripts;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.body.ClassOrInterfaceDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.*;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.github.javaparser.metamodel.MethodCallExprMetaModel;
import com.github.javaparser.resolution.MethodUsage;
import com.github.javaparser.symbolsolver.javaparsermodel.contexts.MethodCallExprContext;
import com.github.javaparser.symbolsolver.javaparsermodel.contexts.ObjectCreationContext;
import com.github.javaparser.symbolsolver.resolution.MethodResolutionLogic;
import com.google.common.base.Charsets;
import com.google.common.io.Files;
import me.kotko.searchbugapk.support.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SearchFileBug {
    Boolean parentSearch = false;
    Boolean withoutParentSearch = false;
    ArrayList<String> CallMethods = new ArrayList<String>();
    ArrayList<String> CallObjects = new ArrayList<String>();
    ArrayList<String> excludeFields = new ArrayList<String>();
    //    String excludeFields;
    ArrayList<String> NextLevelList = new ArrayList<String>();





    public void SetOptionsSearch(){
        this.CallMethods.add("fromjson");
        this.CallMethods.add("writeToFile");
        this.CallObjects.add("File");


//        this.excludeFields = "android\\.intent\\.extra\\.REFERRER_NAME|android\\.intent\\.extra\\.REFERRER|android:support:fragments|FRAGMENTS_TAG|KEY_ON_READ";
    }

    public SearchFileBug(File projectDir, String id_app, ArrayList ActivityList){
        SetOptionsSearch();

        File searchDir = projectDir;

//        List<String> myList = new ArrayList<String>(Arrays.asList(id_app.split("\\.")));
//        String firstFolder = myList.get(0);
//        searchDir = new File(projectDir.getPath()+"/sources/"+firstFolder+"/");

        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {

            try {
                if(!withoutParentSearch) {
                    if (ActivityList.contains(path)) {

                        try {
                            new VoidVisitorAdapter<Object>() {
                                @Override
                                    public void visit(ObjectCreationExpr n, Object arg) {
//                                public void visit(MethodCallExpr n, Object arg) {
                                    super.visit(n, arg);
//                                    System.out.println("sss");
                                    if(n.getTypeAsString().equals("File")){
//                                    if (n.getNameAsString().equals("write") || n.getNameAsString().equals("writeToFile")) {
//                                    if (n.getNameAsString().equals("FileInputStream")) {
                                        String foundtext = n.toString();
                                        WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                        String CurrentActivity = WorkActivity.GetCurrentActivity();
                                        String CurrentActivityName = WorkActivity.GetCurrentActivityName();
                                        String ParentActivity = "";
                                        String content = n.getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNodeForChildren().toString();
                                        //                                        System.out.println(projectDir+path);
                                        //                                        String content = null;
                                        //                                        try {
                                        //                                            content = Files.asCharSource(new File(projectDir+path), Charsets.UTF_8).read();
                                        //                                        } catch (IOException e) {
                                        //                                            e.printStackTrace();
                                        //                                        }
                                        String text = path + " >>> " + "<b>new File is:</b> <span style=\"user-select: all;\" class=\"text-danger\">" + foundtext + "</span>";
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
                            }.visit(StaticJavaParser.parse(file), null);
                        } catch (IllegalStateException | ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
                            //                        e.printStackTrace();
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
//                                                    public void visit(ObjectCreationExpr n, Object arg) {
                                                        public void visit(MethodCallExpr n, Object arg) {
                                                        super.visit(n, arg);
//                                                        if(n.getTypeAsString().equals("FileOutputStream")){
                                                            if(n.getNameAsString().equals("write") || n.getNameAsString().equals("writeToFile")){


//                                                                try {
//                                                                    new VoidVisitorAdapter<Object>() {
//                                                                        @Override
//                                                                        public void visit(MethodCallExpr nn, Object arg) {
//                                                                            super.visit(nn, arg);
//                                                                            if(nn.getNameAsString().equals("getIntent") || nn.getNameAsString().equals("getStringExtra") || nn.getNameAsString().equals("getString")){
                                                                                String foundtext = n.toString();
                                                                                WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                                                                String CurrentActivity = WorkActivity.GetCurrentActivity();
                                                                                String CurrentActivityName = WorkActivity.GetCurrentActivityName();

                                                                                 String content = n.getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNodeForChildren().toString();
                                                                                String ParentActivity = CurrentFilepath.replace(".java", "").replace("/", ".").replace(".sources.", "");
                                                                                String text = CurrentActivityFile+" >>> "+"<b>new File is:</b> <span style=\"user-select: all;\" class=\"text-danger\">"+foundtext+"</span>";
                                                                                String text1 = SearchBug.MD5(text);
                                                                                if (!SaveReportBug.existInFile(text1)) {
                                                                                    try {
                                                                                        new SaveReportBug(content, text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
                                                                                    } catch (IOException e) {
                                                                                        //                                                e.printStackTrace();
                                                                                    }
                                                                                }
//                                                                            }
//                                                                        }
//                                                                    }.visit(StaticJavaParser.parse(currentFile), null);
//
//                                                                } catch (FileNotFoundException | StackOverflowError | ClassCastException | ParseProblemException | IndexOutOfBoundsException e) {
////                                                                  e.printStackTrace();
//                                                                }



                                                        }

                                                    }
                                                }.visit(StaticJavaParser.parse(currentFile), null);

                                            } catch (FileNotFoundException | StackOverflowError | ClassCastException | ParseProblemException | IndexOutOfBoundsException e) {
//                                                e.printStackTrace();

                                            }
                                        }

                                    } catch (ClassCastException | ParseProblemException | StackOverflowError | IndexOutOfBoundsException e) {
//                                        e.printStackTrace();

                                    }

                                }

                        }
                    }



                }
            }catch (NullPointerException e){

            }

        }).explore(searchDir);
    }
}






