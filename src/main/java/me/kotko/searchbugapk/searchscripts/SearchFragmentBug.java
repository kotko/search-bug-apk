package me.kotko.searchbugapk.searchscripts;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import me.kotko.searchbugapk.support.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.CompilationUnit;
import com.github.javaparser.ast.body.FieldDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import me.kotko.searchbugapk.support.*;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;


public class SearchFragmentBug {
    Boolean parentSearch = false;
    Boolean allFiles = true;
    ArrayList<String> CallMethods = new ArrayList<String>();
    String excludeFields;
    String  AcceptFields;
    ArrayList<String> NextLevelList = new ArrayList<String>();

    public void SetOptionsSearch(){
//        this.CallMethods.add("instantiate");


//        this.CallMethods.add("createPackageContext");
//        this.CallMethods.add("loadLibrary");

//        this.CallMethods.add("getSerializableExtra");
//        this.CallMethods.add("getSerializable");

////        this.CallMethods.add("get");


//        this.CallMethods.add("getString");


//        this.CallMethods.add("launchUrl");
//        this.CallMethods.add("loadUrl");
//        this.CallMethods.add("getBundleExtra");
//        this.CallMethods.add("getExtras");
//        this.CallMethods.add("openURL");


//        this.CallMethods.add("onDownloadStart");

//        this.CallMethods.add("getSerializableExtra");
//        this.CallMethods.add("getSerializable");

//        this.CallMethods.add("getStringExtra");
//        this.CallMethods.add("getQueryParameter");
//        this.CallMethods.add("getString");

//        this.CallMethods.add("getParcelableExtra");
//        this.CallMethods.add("getParcelable");
//
//        this.CallMethods.add("getData");
//        this.CallMethods.add("getDataString");




//        this.CallMethods.add("loadLibrary");
//        this.CallMethods.add("createNewFile");
//        this.CallMethods.add("forName");
//        this.CallMethods.add("write");
//        this.CallMethods.add("openFileDescriptor");
//        this.CallMethods.add("fromFile");
//        this.CallMethods.add("getContentResolver");
//        this.CallMethods.add("call");
//        this.CallMethods.add("query");
//        this.CallMethods.add("openFile");
//        this.CallMethods.add("exec");



//        this.CallMethods.add("uploadFile");
//        this.CallMethods.add("forName");
//        this.AcceptFields = ".*thumb.*|.*STREAM.*|.*photo.*|.*upload.*|.*img.*|.*download.*|.*thumbnail.*|.*avatar.*|.*back.*|.*text.*|.*json.*|.*data.*|.*host.*|.*server.*|.*window.*|.*redirect.*|.*site.*|.*suite.*|.*landing.*|.*html.*|.*page.*|.*content.*|.*adress.*|.*http.*|.*img.*|.*uri.*|.*webview.*|.*web.*|.*browser.*|.*link.*|.*deeplink.*|.*url.*|.*path.*|.*file.*|.*intent.*|.*next.*|.*image.*|.*src.*";
//        this.AcceptFields = ".*thumb.*|.*STREAM.*|.*photo.*|.*upload.*|.*img.*|.*download.*|.*thumbnail.*|.*avatar.*|.*back.*|.*json.*|.*data.*|.*host.*|.*server.*|.*window.*|.*redirect.*|.*site.*|.*suite.*|.*landing.*|.*html.*|.*page.*|.*content.*|.*adress.*|.*http.*|.*img.*|.*uri.*|.*webview.*|.*web.*|.*browser.*|.*link.*|.*deeplink.*|.*url.*|.*path.*|.*file.*|.*next.*|.*image.*|.*src.*";
        this.AcceptFields = ".*"; //temporarily
        this.excludeFields = "android\\.intent\\.extra\\.REFERRER_NAME|android\\.intent\\.extra\\.REFERRER|android:support:fragments|FRAGMENTS_TAG|KEY_ON_READ";
    }

    public SearchFragmentBug(File projectDir, String id_app, ArrayList ActivityList){
        SetOptionsSearch();

        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {
            try {
                if(ActivityList.contains(path) || allFiles) {

                    try {
                        new VoidVisitorAdapter<Object>() {
                            @Override
//                            public void visit(MethodDeclaration n, Object arg) {
                            public void visit(MethodCallExpr n, Object arg) {
                                super.visit(n, arg);

                                if(CallMethods.contains(n.getNameAsString())){

//                                    Optional<CompilationUnit> source_code = n.findCompilationUnit();

//                                    source_code.get().findAll(FieldDeclaration.class).stream().forEach(f -> System.out.println("Check" + f.getRange().map(r ->r.begin.line).orElse(-1)));

                                    int field = 0;
                                    if(!n.getArguments().isEmpty()){
                                        field = n.getArguments().size();
                                    }else{
//                                        field = n.toString();
                                    }
//                                    System.out.println(field);
                                    Boolean CheckResources = false;
//                                    System.out.println(n.getParentNode().get().toString());
//                                    if(n.toString().matches(".*getResources.*")){
//                                        CheckResources = true;
//                                    }

//                                     System.out.println(field);
//                                    if(field.toString().matches(".*(?i)("+AcceptFields+").*") && !field.toString().matches(".*("+excludeFields+").*")){

//                                    if(field.isEmpty() || field.matches(".*(?i)("+AcceptFields+").*") && !field.matches(".*("+excludeFields+").*") && !CheckResources){

                                    if(field == 3 && !CheckResources){
//                                    if(field.isEmpty() || !field.matches(".*("+excludeFields+").*")){

                                        WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                        String CurrentActivity = WorkActivity.GetCurrentActivity();
                                        String CurrentActivityName = WorkActivity.GetCurrentActivityName();

                                        String ParentActivity = "";
                                        String block = "<span class=\"text-danger\">" + n.toString()+"</span";


//                                        if(n.toString().matches(".*(getSerializable|getSerializableExtra|getParcelableExtra|getParcelable).*") && n.getParentNode().get().getChildNodes().get(0).toString().matches("Intent|Class|Object")){

//                                        if(n.toString().matches(".*(getParcelableExtra|getParcelable).*") && n.getParentNode().get().getChildNodes().get(0).toString().matches("Parcelable")){
//                                            block = "<span class=\"text-danger\">Parcelable > CHECK!!!: " + n.toString()+"</span";
//                                        }
//                                        if(n.toString().matches(".*(getParcelableExtra|getParcelable).*") && n.getParentNode().get().getChildNodes().get(0).toString().matches("Uri")){
//                                            block = "<span class=\"text-danger\">Uri > CHECK!!!: " + n.toString()+"</span";
//                                        }
//                                        if(n.toString().matches(".*(getSerializableExtra|getSerializable).*")){
//                                            block = "<span class=\"text-danger\">Serializable > CHECK!!!: " + n.toString()+"</span";
//                                        }
//                                        if(n.toString().matches(".*(getSerializableExtra|getSerializable).*") && n.getParentNode().get().getChildNodes().get(0).toString().matches("Intent|Class|Object")){
//                                            block = "<span class=\"text-danger\">Serializable Intent > CHECK!!!: " + n.toString()+"</span";
//                                        }
//                                        if(n.toString().matches(".*(getParcelableExtra|getParcelable).*") && n.getParentNode().get().getChildNodes().get(0).toString().matches("Intent|Class|Object")){
//                                            block = "<span class=\"text-danger\">Parcelable Intent > CHECK!!!: " + n.toString()+"</span";
//                                        }
//
//                                        if(n.toString().matches(".*(getParcelableExtra|getParcelable).*") && n.getParentNode().get().getChildNodes().get(0).toString().matches("PendingIntent") || n.getParentNode().get().getParentNode().get().getParentNode().toString().matches(".*PendingIntent.*")){
//                                            block = "<span class=\"text-danger\">PendingIntent > CHECK!!!: " + n.toString()+"</span";
//                                        }
////                                        System.out.println();
//                                        if(n.getParentNode().get().getParentNode().get().getParentNode().toString().matches(".*startActivity.*") || n.getParentNode().get().getChildNodes().get(0).toString().matches(".*startActivity.*")){
//                                            block = "<span class=\"text-danger\">startActivity > CHECK!!!: " + n.toString()+"</span";
//                                        }

//                                        text = CurrentActivityFile+" >>> <span class=\"text-danger\">Webview CHECK!!!: " + n.toString()+"</span";


                                        String text1 = SearchBug.MD5(path+block);
                                        String text = path+" >>> "+block;
                                        String content = "";
//                                        String content = n.getParentNode().toString();
//                                        if(n.getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNodeForChildren().toString().equals("")){
//                                            content = n.getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNodeForChildren().toString();
//                                        }else{
//                                            content = n.getParentNode().get().getParentNodeForChildren().toString();
//                                        }

                                        if (!SaveReportBug.existInFile(text1) && !block.equals("")) {
                                            try {
                                                new SaveReportBug(content, text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
                                            } catch (IOException e) {
//                                                e.printStackTrace();
                                            }
                                        }

                                    }
                                }
                            }
                        }.visit(StaticJavaParser.parse(file), null);

                    } catch (ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
//                        e.printStackTrace();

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
                                                    public void visit(MethodCallExpr n, Object arg) {
                                                        super.visit(n, arg);

                                                        if (CallMethods.contains(n.getNameAsString())) {
                                                            String field = n.getArguments().get(0).toString();
                                                            if (!field.matches(".*(" +excludeFields+ ").*")) {

                                                                WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                                                String CurrentActivity = WorkActivity.GetCurrentActivity();
                                                                String CurrentActivityName = WorkActivity.GetCurrentActivityName();

                                                                String ParentActivity = CurrentFilepath;
//                                                                String text = CurrentActivityFile+" >>> "+n.toString();


                                                                String block = "<span class=\"text-danger\">" + n.toString()+"</span";


//                                        if(n.toString().matches(".*(getSerializable|getSerializableExtra|getParcelableExtra|getParcelable).*") && n.getParentNode().get().getChildNodes().get(0).toString().matches("Intent|Class|Object")){

                                                                if(n.toString().matches(".*(getParcelableExtra|getParcelable).*") && n.getParentNode().get().getChildNodes().get(0).toString().matches("Parcelable")){
                                                                    block = "<span class=\"text-danger\">Parcelable > CHECK!!!: " + n.toString()+"</span";
                                                                }
                                                                if(n.toString().matches(".*(getParcelableExtra|getParcelable).*") && n.getParentNode().get().getChildNodes().get(0).toString().matches("Uri")){
                                                                    block = "<span class=\"text-danger\">Uri > CHECK!!!: " + n.toString()+"</span";
                                                                }
                                                                if(n.toString().matches(".*(getSerializableExtra|getSerializable).*")){
                                                                    block = "<span class=\"text-danger\">Serializable > CHECK!!!: " + n.toString()+"</span";
                                                                }
                                                                if(n.toString().matches(".*(getSerializableExtra|getSerializable).*") && n.getParentNode().get().getChildNodes().get(0).toString().matches("Intent|Class|Object")){
                                                                    block = "<span class=\"text-danger\">Serializable Intent > CHECK!!!: " + n.toString()+"</span";
                                                                }
                                                                if(n.toString().matches(".*(getParcelableExtra|getParcelable).*") && n.getParentNode().get().getChildNodes().get(0).toString().matches("Intent|Class|Object")){
                                                                    block = "<span class=\"text-danger\">Parcelable Intent > CHECK!!!: " + n.toString()+"</span";
                                                                }

                                                                if(n.toString().matches(".*(getParcelableExtra|getParcelable).*") && n.getParentNode().get().getChildNodes().get(0).toString().matches("PendingIntent") || n.getParentNode().get().getParentNode().get().getParentNode().toString().matches(".*PendingIntent.*")){
                                                                    block = "<span class=\"text-danger\">PendingIntent > CHECK!!!: " + n.toString()+"</span";
                                                                }
//                                        System.out.println();
                                                                if(n.getParentNode().get().getParentNode().get().getParentNode().toString().matches(".*startActivity.*") || n.getParentNode().get().getChildNodes().get(0).toString().matches(".*startActivity.*")){
                                                                    block = "<span class=\"text-danger\">startActivity > CHECK!!!: " + n.toString()+"</span";
                                                                }

                                                                String text = CurrentActivityFile+" >>> "+block;

                                                                String text1 = SearchBug.MD5(block);
                                                                String content = n.getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNode().get().getParentNodeForChildren().toString();
                                                                if(!SaveReportBug.existInFile(text1)){
                                                                    try {
                                                                        new SaveReportBug(content, text1, text, CurrentActivity, CurrentActivityFile, id_app, CurrentActivityName, ParentActivity);
                                                                    } catch (IOException e) {
//                                                                        e.printStackTrace();
                                                                    }
                                                                }



                                                            }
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




                }
            }catch (NullPointerException e){

            }

        }).explore(projectDir);
    }
}
