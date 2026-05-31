package com;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

public class ScoreQuery {
    private final SimpleDateFormat dateFormat;

    public ScoreQuery() {
        dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    }

    public void queryMain(ScoreInput scoreInput) {
        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.println("\n==================== 成绩查询子菜单 ====================");
            System.out.println("1. 根据学号查询学生信息");
            System.out.println("2. 根据姓名查询学生信息");
            System.out.println("3. 查看全部学生信息");
            System.out.println("4. 查询不及格学生列表");
            System.out.println("0. 返回上一级菜单");
            System.out.print("请选择查询功能编号：");

            int choice;
            try {
                choice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("输入非法，请输入数字编号！");
                scanner.next();
                continue;
            }

            switch (choice) {
                case 1:
                    queryByStuId(scoreInput);
                    break;
                case 2:
                    queryByStuName(scoreInput);
                    break;
                case 3:
                    showAllStudent(scoreInput);
                    break;
                case 4:
                    showFailedStudents(scoreInput);
                    break;
                case 0:
                    System.out.println("退出查询模块");
                    return;
                default:
                    System.out.println("编号不存在，请重新选择！");
            }
        }
    }

    private void queryByStuId(ScoreInput scoreInput) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入需要查询的学生学号：");
        int stuId;
        try {
            stuId = sc.nextInt();
        } catch (Exception e) {
            System.out.println("学号格式错误，查询失败！");
            writeOperateLog("按学号查询失败：输入非数字");
            sc.next();
            return;
        }

        int index = findIndexById(scoreInput, stuId);
        if (index == -1) {
            System.out.println("未查询到该学号对应的学生！");
            writeOperateLog("按学号查询失败：学号" + stuId + "不存在");
        } else {
            showSingleStudent(scoreInput, index);
            writeOperateLog("按学号查询成功：学号" + stuId);
        }
    }

    private void queryByStuName(ScoreInput scoreInput) {
        Scanner sc = new Scanner(System.in);
        System.out.print("请输入需要查询的学生姓名：");
        String stuName = sc.next();
        boolean hasData = false;

        System.out.println("---------- 查询结果 ----------");
        for (int i = 0; i < scoreInput.getCurrentCount(); i++) {
            if (scoreInput.getStudentNameArray()[i].equals(stuName)) {
                showSingleStudent(scoreInput, i);
                hasData = true;
            }
        }

        if (!hasData) {
            System.out.println("未查询到该姓名对应的学生！");
            writeOperateLog("按姓名查询失败：姓名" + stuName + "不存在");
        } else {
            writeOperateLog("按姓名查询成功：姓名" + stuName);
        }
    }

    private void showFailedStudents(ScoreInput scoreInput) {
        int count = 0;
        System.out.println("\n========== 不及格学生列表 ==========");
        for (int i = 0; i < scoreInput.getCurrentCount(); i++) {
            double java = scoreInput.getJavaScoreArray()[i];
            double python = scoreInput.getPythonScoreArray()[i];
            double english = scoreInput.getEnglishScoreArray()[i];
            if (java < 60 || python < 60 || english < 60) {
                System.out.println("学号：" + scoreInput.getStudentIdArray()[i] + " 姓名：" + scoreInput.getStudentNameArray()[i]);
                count++;
            }
        }
        if (count == 0) {
            System.out.println("暂无不及格学生");
        }
        writeOperateLog("查询不及格学生：共" + count + "人");
    }

    private int findIndexById(ScoreInput scoreInput, int id) {
        int[] idArr = scoreInput.getStudentIdArray();
        for (int i = 0; i < scoreInput.getCurrentCount(); i++) {
            if (idArr[i] == id) {
                return i;
            }
        }
        return -1;
    }

    private void showSingleStudent(ScoreInput scoreInput, int index) {
        System.out.println("学号：" + scoreInput.getStudentIdArray()[index]);
        System.out.println("姓名：" + scoreInput.getStudentNameArray()[index]);
        System.out.println("Java成绩：" + scoreInput.getJavaScoreArray()[index]);
        System.out.println("Python成绩：" + scoreInput.getPythonScoreArray()[index]);
        System.out.println("English成绩：" + scoreInput.getEnglishScoreArray()[index]);
        double total = scoreInput.getJavaScoreArray()[index] + scoreInput.getPythonScoreArray()[index] + scoreInput.getEnglishScoreArray()[index];
        System.out.println("三门课程总分：" + total);
        System.out.println("平均分：" + total / 3);
    }

    private void showAllStudent(ScoreInput scoreInput) {
        int count = scoreInput.getCurrentCount();
        if (count == 0) {
            System.out.println("当前系统中暂无学生数据！");
            writeOperateLog("查看全部学生：无数据");
            return;
        }
        System.out.println("========== 全体学生信息列表 ==========");
        for (int i = 0; i < count; i++) {
            System.out.print("学号：" + scoreInput.getStudentIdArray()[i] + "  ");
            System.out.print("姓名：" + scoreInput.getStudentNameArray()[i] + "  ");
            System.out.print("Java：" + scoreInput.getJavaScoreArray()[i] + "  ");
            System.out.print("Python：" + scoreInput.getPythonScoreArray()[i] + "  ");
            System.out.println("English：" + scoreInput.getEnglishScoreArray()[i]);
        }
        writeOperateLog("查看全部学生：共" + count + "条数据");
    }

    private void writeOperateLog(String logInfo) {
        String time = dateFormat.format(new Date());
        System.out.println("[系统日志][" + time + "] " + logInfo);
    }
}