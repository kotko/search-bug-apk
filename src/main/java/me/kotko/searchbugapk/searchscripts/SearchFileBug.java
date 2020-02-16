package me.kotko.searchbugapk.searchscripts;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import me.kotko.searchbugapk.support.DirExplorer;
import me.kotko.searchbugapk.support.SaveReportBug;
import me.kotko.searchbugapk.support.SearchInNextLevel;
import me.kotko.searchbugapk.support.WorkActivity;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SearchFileBug {
    Boolean parentSearch = false;
    ArrayList<String> CallMethods = new ArrayList<String>();
    ArrayList<String> excludeFields = new ArrayList<String>();
    //    String excludeFields;
    ArrayList<String> NextLevelList = new ArrayList<String>();


    public String MD5(String str) {
        byte[] encodedBytes = Base64.getEncoder().encode(str.getBytes());
//            System.out.println("encodedBytes " + new String(encodedBytes));
        return new String(encodedBytes);
    }


    public void SetOptionsSearch(){
        this.CallMethods.add("openFileOutput");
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
                if(ActivityList.contains(path)) {

                    try {
                        new VoidVisitorAdapter<Object>() {
                            @Override
                            public void visit(MethodCallExpr n, Object arg) {
                                super.visit(n, arg);



//                                   Pattern p = Pattern.compile(".*new File.*");
//                                   Matcher m = p.matcher(n.toString());
//                                   if(m.find()){
                                    String field = n.toString();
//                                    System.out.println(field);
                                    if (field.matches(".*new File\\((.*)\\)")) {
//                                    if (CallMethods.contains(n.getNameAsString())) {
//                                        System.out.println(field);
//                                        if (!excludeFields.contains(Action) && !Action.matches(".*com\\.huawei\\.android.*") && !Action.matches(".*appmonet-broadcast.*") && !Action.matches(".*com\\.appboy.*") && !Action.matches(".*com\\.facebook.*") && !Action.matches(".*com\\.google\\.firebase.*") && !Action.matches(".*android\\.intent\\.action\\.(DIAL|MAIN|GET_CONTENT|INSERT|VIEW|PICK|SEND|EDIT).*") && !Action.matches(".*com\\.google\\.android.*")) {
                                            WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                            String CurrentActivity = WorkActivity.GetCurrentActivity();
                                            String CurrentActivityName = WorkActivity.GetCurrentActivityName();
                                            String ParentActivity = "";
                                            String text = path + " >>> " + "<b>new File is:</b> <span style=\"user-select: all;\" class=\"text-danger\">" + n.toString() + "</span>";
                                            String text1 = MD5(text);
                                            if (!SaveReportBug.existInFile(text1)) {
                                                try {
                                                    new SaveReportBug(text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
                                                } catch (IOException e) {
                                                    //                                                e.printStackTrace();
                                                }
                                            }
//                                        }
//                                    }
                                    }
                            }
                        }.visit(StaticJavaParser.parse(file), null);
                    } catch (IllegalStateException | ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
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

                                                        Pattern p = Pattern.compile(".*new File(.*)");
                                                        Matcher m = p.matcher(n.toString());
                                                        if(m.find()){
                                                            String Action = m.group(1);
                                                            //                                   System.out.println(Action);
                                                            //                                if(!excludeFields.contains(Action) && !Action.matches(".*com\\.huawei\\.android.*") && !Action.matches(".*appmonet-broadcast.*") && !Action.matches(".*com\\.appboy.*") && !Action.matches(".*com\\.facebook.*") && !Action.matches(".*com\\.google\\.firebase.*") && !Action.matches(".*android\\.intent\\.action\\.(DIAL|MAIN|GET_CONTENT|INSERT|VIEW|PICK|SEND|EDIT).*") && !Action.matches(".*com\\.google\\.android.*")){
                                                            WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                                            String CurrentActivity = WorkActivity.GetCurrentActivity();
                                                            String CurrentActivityName = WorkActivity.GetCurrentActivityName();


//                                                            String text1 = MD5(n.toString());

                                                            String ParentActivity = CurrentFilepath.replace(".java", "").replace("/", ".").replace(".sources.", "");
                                                            String text = CurrentActivityFile+" >>> "+"<b>new File is:</b> <span style=\"user-select: all;\" class=\"text-danger\">"+n.toString()+"</span>";
                                                            String text1 = MD5(text);
                                                            if (!SaveReportBug.existInFile(text1)) {
                                                                try {
                                                                    new SaveReportBug(text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
                                                                } catch (IOException e) {
                                                                    //                                                e.printStackTrace();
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

        }).explore(searchDir);
    }
}






