package me.kotko.searchbugapk.searchscripts.v2;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import me.kotko.searchbugapk.support.DirExplorer;
import me.kotko.searchbugapk.support.SaveReportBug;
import me.kotko.searchbugapk.support.SearchBug;
import me.kotko.searchbugapk.support.WorkActivity;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;


public class TheftArbitraryFilesBug {
    Boolean parentSearch = false;
    Boolean allFiles = true;
    ArrayList<String> CallMethods = new ArrayList<String>();
    String excludeFields;
    String  AcceptFields;
    ArrayList<String> NextLevelList = new ArrayList<String>();

    public void SetOptionsSearch(){
        this.CallMethods.add("WebResourceResponse");

//        this.AcceptFields = ".*thumb.*|.*STREAM.*|.*photo.*|.*upload.*|.*img.*|.*download.*|.*thumbnail.*|.*avatar.*|.*back.*|.*text.*|.*json.*|.*data.*|.*host.*|.*server.*|.*window.*|.*redirect.*|.*site.*|.*suite.*|.*landing.*|.*html.*|.*page.*|.*content.*|.*adress.*|.*http.*|.*img.*|.*uri.*|.*webview.*|.*web.*|.*browser.*|.*link.*|.*deeplink.*|.*url.*|.*path.*|.*file.*|.*intent.*|.*next.*|.*image.*|.*src.*";
        this.AcceptFields = ".*"; //temporarily
        this.excludeFields = "android\\.intent\\.extra\\.REFERRER_NAME|android\\.intent\\.extra\\.REFERRER|KEY_ON_READ|android.support.v4.*";
    }

    public TheftArbitraryFilesBug(File projectDir, String id_app, ArrayList ActivityList){
        SetOptionsSearch();

        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {
            try {
//                if(allFiles && (path.equals("/sources/p022g/p446t/w1/Navigator.java") || path.equals("/sources/com/vk/core/fragments/FragmentEntry.java"))){ //&& (path.equals("/sources/p022g/p446t/w1/Navigator.java") || path.equals("/sources/com/vk/core/fragments/FragmentEntry.java"))
                if(allFiles){ //&& (path.equals("/sources/p022g/p446t/w1/Navigator.java") || path.equals("/sources/com/vk/core/fragments/FragmentEntry.java"))
                    try {
                        new VoidVisitorAdapter<Object>() {
                            @Override
                            public void visit(BlockStmt nn, Object arg) {
                                super.visit(nn, arg);
//                                System.out.println(nn);
                                try{
                                    new VoidVisitorAdapter<Object>() {
                                        @Override
                                        public void visit(MethodCallExpr n, Object args) {
                                            super.visit(n, args);
                                            if(CallMethods.contains(n.getNameAsString())) {
                                                    System.out.println(n.getParentNode().get());

                                                    WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                                    String CurrentActivity = WorkActivity.GetCurrentActivity();
                                                    String CurrentActivityName = WorkActivity.GetCurrentActivityName();

                                                    String ParentActivity = "";
                                                    String block = n.toString();

                                                    String text1 = SearchBug.MD5(path+block);
                                                    String text = path+" >>> "+block;


                                                    String content = nn.getParentNode().get().toString();

                                                    if (!SaveReportBug.existInFile(text1) && !block.equals("")) {
                                                        try {
                                                            new SaveReportBug(content, text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
                                                        } catch (IOException e) {
            //                                                e.printStackTrace();
                                                        }
                                                    }
                                            }
                                        }
                                    }.visit(StaticJavaParser.parseBlock(nn.toString()), null);
                                }catch (ParseProblemException e ){
//                                    e.printStackTrace();
                                }


//                                try {
//                                    new VoidVisitorAdapter<Object>() {
//                                        @Override
//                                        public void visit(MethodCallExpr n, Object arg) {
//                                            super.visit(n, arg);
//                                            System.out.println(n);
//                                            if(CallMethods.contains(n.getNameAsString())) {
//                                                if(n.getParentNode().get().toString().matches(".*(\\(Class\\)).*")){
//                                                    System.out.println(n.getParentNode().get());
//
//                                                    WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
//                                                    String CurrentActivity = WorkActivity.GetCurrentActivity();
//                                                    String CurrentActivityName = WorkActivity.GetCurrentActivityName();
//
//                                                    String ParentActivity = "";
//                                                    String block = n.toString();
//
//                                                    String text1 = SearchBug.MD5(path+block);
//                                                    String text = path+" >>> "+block;
//
//                                                    String content = "";
//
//                                                    if (!SaveReportBug.existInFile(text1) && !block.equals("")) {
//                                                        try {
//                                                            new SaveReportBug(content, text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
//                                                        } catch (IOException e) {
//            //                                                e.printStackTrace();
//                                                        }
//                                                    }
//                                                }
//                                            }
//                                        }
//                                    }.visit(StaticJavaParser.parse(new File(nn.toString())), null);
//
//                                } catch ( ClassCastException | FileNotFoundException |  StackOverflowError | ParseProblemException | IndexOutOfBoundsException e) {
////                                    e.printStackTrace();
//                                }

                            }
                        }.visit(StaticJavaParser.parse(file), null);

                    } catch (IllegalStateException | ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
//                        e.printStackTrace();
                    }







//
//                    try {
//                        new VoidVisitorAdapter<Object>() {
//                            @Override
//                            public void visit(MethodCallExpr n, Object arg) {
//                                super.visit(n, arg);
////                                System.out.println(n);
//                                if(CallMethods.contains(n.getNameAsString())) {
//                                    if(n.getParentNode().get().toString().matches(".*(\\(Class\\)).*")){
//                                        System.out.println(n.getParentNode().get());
//
//                                        WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
//                                        String CurrentActivity = WorkActivity.GetCurrentActivity();
//                                        String CurrentActivityName = WorkActivity.GetCurrentActivityName();
//
//                                        String ParentActivity = "";
//                                        String block = n.toString();
//
//                                        String text1 = SearchBug.MD5(path+block);
//                                        String text = path+" >>> "+block;
//
//                                        String content = "";
//
//                                        if (!SaveReportBug.existInFile(text1) && !block.equals("")) {
//                                            try {
//                                                new SaveReportBug(content, text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
//                                            } catch (IOException e) {
////                                                e.printStackTrace();
//                                            }
//                                        }
//                                    }
//                                }
//                            }
//                        }.visit(StaticJavaParser.parse(file), null);
//
//                    } catch (FileNotFoundException | ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException e) {
////                                    e.printStackTrace();
//                    }



                }
            }catch (NullPointerException e){

            }

        }).explore(projectDir);
    }
}
