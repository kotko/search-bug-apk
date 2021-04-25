package me.kotko.searchbugapk.searchscripts.v3;

import com.github.javaparser.ParseProblemException;
import com.github.javaparser.StaticJavaParser;
import com.github.javaparser.ast.body.FieldDeclaration;
import com.github.javaparser.ast.body.MethodDeclaration;
import com.github.javaparser.ast.body.VariableDeclarator;
import com.github.javaparser.ast.expr.FieldAccessExpr;
import com.github.javaparser.ast.expr.MethodCallExpr;
import com.github.javaparser.ast.expr.VariableDeclarationExpr;
import com.github.javaparser.ast.stmt.BlockStmt;
import com.github.javaparser.ast.visitor.VoidVisitorAdapter;
import com.github.javaparser.metamodel.ExpressionMetaModel;
import com.sun.org.apache.xerces.internal.impl.xs.identity.Field;
import com.sun.tools.sjavac.ProblemException;
import javassist.compiler.ast.FieldDecl;
import me.kotko.searchbugapk.support.*;

import javax.swing.text.FieldView;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.rmi.server.ExportException;
import java.util.ArrayList;
import java.util.concurrent.ExecutionException;

//не ищет если активити указана стринг

public class SearchServiceBinderBug {
    ArrayList<String> CallMethods = new ArrayList<String>();
    String excludeFields;
    String  AcceptFields;
    ArrayList<String> NextLevelList = new ArrayList<String>();

    public void SetOptionsSearch(){
        this.CallMethods.add("attachInterface");
    }
    public SearchServiceBinderBug(File projectDir, String id_app, ArrayList ActivityList, String desc){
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
                                        public void visit(MethodCallExpr m, Object arg) {
                                            super.visit(m, arg);
                                            if (CallMethods.contains(m.getNameAsString())) {



                                                if(m.getArguments().get(1).getMetaModel().toString().equals("FieldAccessExpr")){

                                                }else if(m.getArguments().get(1).getMetaModel().toString().equals("NameExpr")){
//                                                    System.out.println(n);
//                                                    System.out.println(n.getArguments().get(1).getMetaModel());
                                                    String descriptor = m.getArguments().get(1).toString();



                                                    try {
                                                        new VoidVisitorAdapter<Object>() {
                                                            @Override
                                                            public void visit(VariableDeclarator n, Object arg) {
                                                                super.visit(n, arg);
                                                                if(n.getName().toString().equals(descriptor)){
                                                                    String Descriptor = n.getInitializer().get().toString();


                                                                    WorkActivity WorkActivity = new WorkActivity(projectDir, ActivityList, path);
                                                                    String CurrentActivity = WorkActivity.GetCurrentActivity();
                                                                    String CurrentActivityName = WorkActivity.GetCurrentActivityName();
                                                                    String ParentActivity = "";
                                                                    String block = m.toString();
                                                                    String text1 = SearchBug.MD5(path + block);
                                                                    String text = path + " >>> " + block;
                                                                    String content = m.toString()+"\nattachInterface(this, "+Descriptor+")";
                                                                    if (!SaveReportBug.existInFile(text1) && !block.equals("")) {
                                                                        try {
                                                                            SaveReportBug.addRow("<div class=\"rowing__block\">");
                                                                            SaveReportBug.addText(id_app, desc);
                                                                            new SaveReportBug(content, text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
                                                                            SaveReportBug.addRow("</div>");
                                                                        } catch (IOException e) {
                                                                        }
                                                                    }
                                                                }

                                                            }
                                                        }.visit(StaticJavaParser.parse(file), null);
                                                    } catch (IllegalStateException | ClassCastException | StackOverflowError | ParseProblemException | IndexOutOfBoundsException | IOException e) {
                                                    }


                                                }else{

                                                }

//                                                if (!SaveReportBug.existInFile(text1) && !block.equals("")) {
//                                                    try {
//                                                        SaveReportBug.addRow("<div class=\"rowing__block\">");
//                                                        SaveReportBug.addText(id_app, desc);
//                                                        new SaveReportBug(content, text1, text, CurrentActivity, path, id_app, CurrentActivityName, ParentActivity);
//                                                        SaveReportBug.addRow("</div>");
//                                                    } catch (IOException e) {
//                                                    }
//                                                }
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
