package me.kotko.searchbugapk.searchscripts.v2;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.expr.ObjectCreationExpr;
import com.github.javaparser.ast.stmt.BlockStmt;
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

public class SearchZipFileBug {
    Boolean parentSearch = false;
    Boolean allFiles = true;
    Boolean nextLevel = true;
    ArrayList<String> CallMethods = new ArrayList<String>();
    String excludeFields;
    String  AcceptFields;
    ArrayList<String> NextLevelList = new ArrayList<String>();

    public void SetOptionsSearch(){
//        this.CallMethods.add("startActivityForResult");
//        this.CallMethods.add("getContentResolver");
//        this.CallMethods.add("ZipFile");
//        this.CallMethods.add("ZipEntry");
        this.CallMethods.add("IntentFilter");

        this.AcceptFields = ".*"; //temporarily
        this.excludeFields = "android\\.intent\\.extra\\.REFERRER_NAME|android\\.intent\\.extra\\.REFERRER|KEY_ON_READ|android.support.v4.*";
    }

    public SearchZipFileBug(File projectDir, String id_app, ArrayList ActivityList, String desc){
        SetOptionsSearch();
        try{
            SaveReportBug.addRow("<div class=\"rowing\">");
            new DirExplorer((level, path, file) -> path.endsWith(".java"), (level, path, file) -> {
                try {
                        try {
                            new VoidVisitorAdapter<Object>() {
                                @Override
                                public void visit(BlockStmt nn, Object arg) {
                                    super.visit(nn, arg);
                                    try {
                                        new VoidVisitorAdapter<Object>() {
                                            @Override
                                            public void visit(ObjectCreationExpr n, Object arg) {
                                                super.visit(n, arg);
//                                                System.out.println(n.getTypeAsString());
                                                if (CallMethods.contains(n.getTypeAsString())) {
//                                                    if (n.toString().matches("(.*,.*)")) {
                                                    WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                                    String CurrentActivity = WorkActivity.GetCurrentActivity();
                                                    String CurrentActivityName = WorkActivity.GetCurrentActivityName();
                                                    String ParentActivity = "";
                                                    String block = n.toString();
                                                    String text1 = SearchBug.MD5(path + block);
                                                    String text = path + " >>> " + block;
                                                    String content = nn.getParentNode().get().toString();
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
                                        }.visit(StaticJavaParser.parseBlock(nn.toString()), null);
                                    }catch (ParseProblemException e){
                                    }
                                }
                            }.visit(StaticJavaParser.parse(file), null);
                        } catch (IllegalStateException | ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
                        }
                }catch (NullPointerException e){
                }
            }).explore(projectDir);
            SaveReportBug.addRow("</div>");
        }catch (Exception e){
        }
    }
}
