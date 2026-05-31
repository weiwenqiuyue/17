package com;

import java.util.Scanner;

public class ScoreInput {
    public static final int MAX_STUDENT_NUM = 100;
    private int[] studentIdArray;
    private String[] studentNameArray;
    private double[] javaScoreArray;
    private double[] pythonScoreArray;
    private double[] englishScoreArray;
    private int currentCount;

    public ScoreInput() {
        studentIdArray = new int[MAX_STUDENT_NUM];
        studentNameArray = new String[MAX_STUDENT_NUM];
        javaScoreArray = new double[MAX_STUDENT_NUM];
        pythonScoreArray = new double[MAX_STUDENT_NUM];
        englishScoreArray = new double[MAX_STUDENT_NUM];
        currentCount = 0;
    }

    public void startInputScore(ScoreQuery scoreQuery) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("==================== 学生成绩录入界面 ====================");
        System.out.println("提示：输入学号为 -1 返回菜单，输入 -2 直接进入成绩查询");

        while (true) {
            if (currentCount >= MAX_STUDENT_NUM) {
                System.out.println("警告：学生数据已达到最大存储上限，无法继续录入！");
                break;
            }

            System.out.print("\n请输入学生学号：");
            int stuId;
            try {
                stuId = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("输入错误！学号必须为数字，请重新操作");
                scanner.next();
                continue;
            }

            if (stuId == -1) {
                System.out.println("已返回主菜单");
                break;
            }

            if (stuId == -2) {
                System.out.println("正在跳转到成绩查询功能...");
                scoreQuery.queryMain(this);
                continue;
            }

            if (isIdExist(stuId)) {
                System.out.println("错误：该学号已存在，请更换学号！");
                continue;
            }

            System.out.print("请输入学生姓名：");
            String stuName = scanner.next();

            double javaScore = getValidScore(scanner, "Java");
            double pythonScore = getValidScore(scanner, "Python");
            double englishScore = getValidScore(scanner, "English");

            studentIdArray[currentCount] = stuId;
            studentNameArray[currentCount] = stuName;
            javaScoreArray[currentCount] = javaScore;
            pythonScoreArray[currentCount] = pythonScore;
            englishScoreArray[currentCount] = englishScore;
            currentCount++;

            System.out.println("学生信息录入成功！当前已录入学生总数：" + currentCount);
            System.out.println("继续录入请输入学号，输入-1返回菜单，输入-2快速查询");
        }
    }

    private boolean isIdExist(int id) {
        for (int i = 0; i < currentCount; i++) {
            if (studentIdArray[i] == id) {
                return true;
            }
        }
        return false;
    }

    private double getValidScore(Scanner sc, String subject) {
        double score;
        while (true) {
            System.out.print("请输入" + subject + "课程成绩：");
            try {
                score = sc.nextDouble();
                if (score >= 0 && score <= 100) {
                    break;
                } else {
                    System.out.println("成绩范围必须在 0 - 100 之间，请重新输入！");
                }
            } catch (Exception e) {
                System.out.println("输入格式错误，请输入数字类型成绩！");
                sc.next();
            }
        }
        return score;
    }

    public int getCurrentCount() {
        return currentCount;
    }

    public int[] getStudentIdArray() {
        return studentIdArray;
    }

    public String[] getStudentNameArray() {
        return studentNameArray;
    }

    public double[] getJavaScoreArray() {
        return javaScoreArray;
    }

    public double[] getPythonScoreArray() {
        return pythonScoreArray;
    }

    public double[] getEnglishScoreArray() {
        return englishScoreArray;
    }
}