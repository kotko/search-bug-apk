package me.kotko.searchbugapk.searchscripts;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.SimpleCharStream;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import me.kotko.searchbugapk.support.DirExplorer;
import me.kotko.searchbugapk.support.SaveReportBug;
import me.kotko.searchbugapk.support.SearchInNextLevel;
import me.kotko.searchbugapk.support.WorkActivity;

import java.io.*;
import java.util.ArrayList;

public class SearchWebviewBug {
    Boolean parentSearch = false;
    ArrayList<String> CallMethods = new ArrayList<String>();
    String  AcceptFields;
    String excludeFields;
//    ArrayList  NextLevelList;
    ArrayList<String> NextLevelList = new ArrayList<String>();
    public String MD5(String md5) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
            byte[] array = md.digest(md5.getBytes());
            StringBuffer sb = new StringBuffer();
            for (int i = 0; i < array.length; ++i) {
                sb.append(Integer.toHexString((array[i] & 0xFF) | 0x100).substring(1,3));
            }
            return sb.toString();
        } catch (java.security.NoSuchAlgorithmException e) {
        }
        return null;
    }
    public void SetOptionsSearch(){
        this.CallMethods.add("getStringExtra");
        this.CallMethods.add("getQueryParameter");
        this.CallMethods.add("get");
        this.CallMethods.add("getString");

        this.excludeFields = "android\\.intent\\.extra\\.REFERRER_NAME|android\\.intent\\.extra\\.REFERRER|android:support:fragments|FRAGMENTS_TAG|KEY_ON_READ";
        this.AcceptFields = "thumb|photo|upload|img|download|thumbnail|avatar|back|text|json|data|host|server|window|redirect|site|suite|landing|html|page|content|adress|http|img|uri|webview|web|browser|link|deeplink|url|path|file|intent|next|image|src";
    }

    public SearchWebviewBug(File projectDir, String id_app, ArrayList ActivityList){
        SetOptionsSearch();

        new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {

            try {
                if(ActivityList.contains(path)) {

                    try {
                        new VoidVisitorAdapter<Object>() {
                            @Override
                            public void visit(MethodCallExpr n, Object arg) {
                                super.visit(n, arg);
                                if(CallMethods.contains(n.getNameAsString())){
                                    String field = n.getArguments().get(0).toString();
                                    if(field.matches(".*(?i)("+AcceptFields+").*") && !field.matches(".*("+excludeFields+").*")){

                                        WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                        String CurrentActivity = WorkActivity.GetCurrentActivity();
                                        String CurrentActivityName = WorkActivity.GetCurrentActivityName();

                                        String ParentActivity = "";
                                        String text = path+" >>> "+n.toString();

                                        if(n.toString().matches(".*getStringExtra.*") && text.matches(".*(.*file.*|.*path.*|.*webview.*|.*url.*).*")){
                                            text = path+" >>> <span class=\"text-danger\">Webview CHECK!!!: " + n.toString()+"</span";
                                        }

                                        String text1 = MD5(text);
                                        if ((WorkActivity.CheckExported() || NextLevelList.contains(path)) && !SaveReportBug.existInFile(text1)) {
                                            try {
                                                new SaveReportBug(text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
                                            } catch (IOException e) {
//                                                e.printStackTrace();
                                            }
                                        }

                                    }
                                }
                            }
                        }.visit(StaticJavaParser.parse(file), null);

                    } catch (ClassCastException | ParseProblemException | IndexOutOfBoundsException | IOException e) {
//                        new RuntimeException(e);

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
                                                            if (field.matches(".*(?i)(" + AcceptFields + ").*")) {

                                                                WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                                                String CurrentActivity = WorkActivity.GetCurrentActivity();
                                                                String CurrentActivityName = WorkActivity.GetCurrentActivityName();

                                                                String ParentActivity = CurrentFilepath;
                                                                String text = CurrentActivityFile+" >>> "+n.toString();

                                                                if(n.toString().matches(".*getStringExtra.*") && text.matches(".*(.*webview.*|.*url.*).*")){
                                                                    text = CurrentActivityFile+" >>> <span class=\"text-danger\">Webview CHECK!!!: " + n.toString()+"</span";
                                                                }

                                                                String text1 = MD5(text);
                                                                if(!SaveReportBug.existInFile(text1)){
                                                                    try {
                                                                        new SaveReportBug(text1, text, CurrentActivity, CurrentActivityFile, id_app, CurrentActivityName, ParentActivity);
                                                                    } catch (IOException e) {
//                                                                        e.printStackTrace();
                                                                    }
                                                                }



                                                            }
                                                        }
                                                    }
                                                }.visit(StaticJavaParser.parse(currentFile), null);

                                            } catch (FileNotFoundException | ClassCastException | ParseProblemException | IndexOutOfBoundsException e) {
//                                                new RuntimeException(e);

                                            }
                                        }

                                    } catch (ClassCastException | ParseProblemException | IndexOutOfBoundsException e) {
//                                        new RuntimeException(e);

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
