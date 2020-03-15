package me.kotko.searchbugapk.searchscripts;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.ImportDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import me.kotko.searchbugapk.support.*;

import java.io.*;
import java.rmi.server.ExportException;
import java.util.ArrayList;

public class SearchPopBug {
    Boolean parentSearch = false;
    Boolean rand = true;
    ArrayList<String> CallMethods = new ArrayList<String>();
    String excludeFields;
    String  AcceptFields;
    ArrayList<String> NextLevelList = new ArrayList<String>();
    public void SetOptionsSearch(){
        this.CallMethods.add("android.webkit.WebResourceResponse");
//        this.AcceptFields = ".*thumb.*|.*photo.*|.*upload.*|.*img.*|.*download.*|.*thumbnail.*|.*avatar.*|.*back.*|.*text.*|.*json.*|.*data.*|.*host.*|.*server.*|.*window.*|.*redirect.*|.*site.*|.*suite.*|.*landing.*|.*html.*|.*page.*|.*content.*|.*adress.*|.*http.*|.*img.*|.*uri.*|.*webview.*|.*web.*|.*browser.*|.*link.*|.*deeplink.*|.*url.*|.*path.*|.*file.*|.*intent.*|.*next.*|.*image.*|.*src.*";
//        this.excludeFields = "android\\.intent\\.extra\\.REFERRER_NAME|android\\.intent\\.extra\\.REFERRER|android:support:fragments|FRAGMENTS_TAG|KEY_ON_READ";
    }

    public SearchPopBug(File projectDir, String id_app, ArrayList ActivityList){
        SetOptionsSearch();

        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {
            try {
                    try {
                        new VoidVisitorAdapter<Object>() {
                            @Override
                            public void visit(ImportDeclaration n, Object arg) {
                                super.visit(n, arg);
//                                System.out.println(n.getNameAsString());
                                if(CallMethods.contains(n.getNameAsString())){

//                                    if(field.isEmpty() || !field.matches(".*("+excludeFields+").*")){

                                        WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                        String CurrentActivity = WorkActivity.GetCurrentActivity();
                                        String CurrentActivityName = WorkActivity.GetCurrentActivityName();

                                        String ParentActivity = "";
                                        String block = "<span class=\"text-danger\">" + n.toString()+"</span";

                                        String text1 = SearchBug.MD5(path+block);
                                        String text = path+" >>> "+block;
                                        String content = "";
//
                                        try{
                                            BufferedWriter writer = new BufferedWriter(new FileWriter("/Users/"+SearchBug.USERNAME+"/Documents/hackerone/Android/search-bug-apk/src/main/resources/results/apk_ids.txt", true));

                                            if(!SearchPopBug.existInFile(id_app)) {
                                                writer.append(id_app+"\n");
                                            }
                                            writer.close();
                                        }catch (Exception e){

                                        }


//                                        if (!SaveReportBug.existInFile(text1) && !block.equals("")) {
//                                            try {
//                                                new SaveReportBug(content, text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
//                                            } catch (IOException e) {
////                                                e.printStackTrace();
//                                            }
//                                        }

                                }
                            }
                        }.visit(StaticJavaParser.parse(file), null);

                    } catch (ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
//                        e.printStackTrace();

                    }
            }catch (NullPointerException e){

            }

        }).explore(projectDir);
    }
    public static Boolean existInFile(String text){
        final String files = "/Users/"+SearchBug.USERNAME+"/Documents/hackerone/Android/search-bug-apk/src/main/resources/results/apk_ids.txt";
        String line = null;
        ArrayList<String> fileContents = new ArrayList<>();
        try {
            FileReader fReader = new FileReader(files);
            BufferedReader fileBuff = new BufferedReader(fReader);
            while ((line = fileBuff.readLine()) != null) {
                fileContents.add(line);
            }
            fileBuff.close();
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        if (fileContents.contains(text) ) {
            return true;
        }else{
            return false;
        }
    }
}
