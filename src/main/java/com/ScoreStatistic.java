package com;

public class ScoreStatistic {

    public void statisticMain(ScoreInput scoreInput) {
        int total = scoreInput.getCurrentCount();
        if (total == 0) {
            System.out.println("暂无学生数据，无法进行成绩统计！");
            return;
        }
        System.out.println("\n==================== 成绩统计结果 ====================");

        double javaAvg = calculateJavaAverage(scoreInput);
        double pythonAvg = calculatePythonAverage(scoreInput);
        double englishAvg = calculateEnglishAverage(scoreInput);
        System.out.printf("Java课程平均分：%.2f\n", javaAvg);
        System.out.printf("Python课程平均分：%.2f\n", pythonAvg);
        System.out.printf("English课程平均分：%.2f\n", englishAvg);

        double javaMax = getJavaMaxScore(scoreInput);
        double javaMin = getJavaMinScore(scoreInput);
        double pythonMax = getPythonMaxScore(scoreInput);
        double pythonMin = getPythonMinScore(scoreInput);
        double englishMax = getEnglishMaxScore(scoreInput);
        double englishMin = getEnglishMinScore(scoreInput);

        System.out.println("Java课程最高分：" + javaMax + "  最低分：" + javaMin);
        System.out.println("Python课程最高分：" + pythonMax + "  最低分：" + pythonMin);
        System.out.println("English课程最高分：" + englishMax + "  最低分：" + englishMin);

        int passNum = countPassStudent(scoreInput);
        double passRate = (double) passNum / total * 100;
        System.out.println("三科全部及格人数：" + passNum);
        System.out.printf("三科及格率：%.2f%%\n", passRate);
        System.out.println("当前参与统计的学生总人数：" + total);
    }

    public void sortByTotalScore(ScoreInput scoreInput) {
        int n = scoreInput.getCurrentCount();
        if (n <= 1) {
            System.out.println("数据量不足，无需排序！");
            return;
        }

        int[] idArr = scoreInput.getStudentIdArray();
        String[] nameArr = scoreInput.getStudentNameArray();
        double[] javaArr = scoreInput.getJavaScoreArray();
        double[] pythonArr = scoreInput.getPythonScoreArray();
        double[] englishArr = scoreInput.getEnglishScoreArray();

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                double total1 = javaArr[j] + pythonArr[j] + englishArr[j];
                double total2 = javaArr[j + 1] + pythonArr[j + 1] + englishArr[j + 1];
                if (total1 < total2) {
                    swapInt(idArr, j, j + 1);
                    swapString(nameArr, j, j + 1);
                    swapDouble(javaArr, j, j + 1);
                    swapDouble(pythonArr, j, j + 1);
                    swapDouble(englishArr, j, j + 1);
                }
            }
        }
        System.out.println("\n========== 按总分降序排序结果 ==========");
        for (int i = 0; i < n; i++) {
            double total = javaArr[i] + pythonArr[i] + englishArr[i];
            System.out.println("第" + (i + 1) + "名： 学号：" + idArr[i] + "  姓名：" + nameArr[i] + "  总分：" + total);
        }
    }

    public double calculateJavaAverage(ScoreInput scoreInput) {
        int count = scoreInput.getCurrentCount();
        double sum = 0.0;
        double[] scores = scoreInput.getJavaScoreArray();
        for (int i = 0; i < count; i++) {
            sum += scores[i];
        }
        return sum / count;
    }

    public double calculatePythonAverage(ScoreInput scoreInput) {
        int count = scoreInput.getCurrentCount();
        double sum = 0.0;
        double[] scores = scoreInput.getPythonScoreArray();
        for (int i = 0; i < count; i++) {
            sum += scores[i];
        }
        return sum / count;
    }

    public double calculateEnglishAverage(ScoreInput scoreInput) {
        int count = scoreInput.getCurrentCount();
        double sum = 0.0;
        double[] scores = scoreInput.getEnglishScoreArray();
        for (int i = 0; i < count; i++) {
            sum += scores[i];
        }
        return sum / count;
    }

    public double getJavaMaxScore(ScoreInput scoreInput) {
        double max = scoreInput.getJavaScoreArray()[0];
        double[] scores = scoreInput.getJavaScoreArray();
        int count = scoreInput.getCurrentCount();
        for (int i = 1; i < count; i++) {
            if (scores[i] > max) max = scores[i];
        }
        return max;
    }

    public double getJavaMinScore(ScoreInput scoreInput) {
        double min = scoreInput.getJavaScoreArray()[0];
        double[] scores = scoreInput.getJavaScoreArray();
        int count = scoreInput.getCurrentCount();
        for (int i = 1; i < count; i++) {
            if (scores[i] < min) min = scores[i];
        }
        return min;
    }

    public double getPythonMaxScore(ScoreInput scoreInput) {
        double max = scoreInput.getPythonScoreArray()[0];
        double[] scores = scoreInput.getPythonScoreArray();
        int count = scoreInput.getCurrentCount();
        for (int i = 1; i < count; i++) {
            if (scores[i] > max) max = scores[i];
        }
        return max;
    }

    public double getPythonMinScore(ScoreInput scoreInput) {
        double min = scoreInput.getPythonScoreArray()[0];
        double[] scores = scoreInput.getPythonScoreArray();
        int count = scoreInput.getCurrentCount();
        for (int i = 1; i < count; i++) {
            if (scores[i] < min) min = scores[i];
        }
        return min;
    }

    public double getEnglishMaxScore(ScoreInput scoreInput) {
        double max = scoreInput.getEnglishScoreArray()[0];
        double[] scores = scoreInput.getEnglishScoreArray();
        int count = scoreInput.getCurrentCount();
        for (int i = 1; i < count; i++) {
            if (scores[i] > max) max = scores[i];
        }
        return max;
    }

    public double getEnglishMinScore(ScoreInput scoreInput) {
        double min = scoreInput.getEnglishScoreArray()[0];
        double[] scores = scoreInput.getEnglishScoreArray();
        int count = scoreInput.getCurrentCount();
        for (int i = 1; i < count; i++) {
            if (scores[i] < min) min = scores[i];
        }
        return min;
    }

    public int countPassStudent(ScoreInput scoreInput) {
        int pass = 0;
        int count = scoreInput.getCurrentCount();
        double[] java = scoreInput.getJavaScoreArray();
        double[] python = scoreInput.getPythonScoreArray();
        double[] english = scoreInput.getEnglishScoreArray();
        for (int i = 0; i < count; i++) {
            if (java[i] >= 60 && python[i] >= 60 && english[i] >= 60) {
                pass++;
            }
        }
        return pass;
    }

    private void swapInt(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    private void swapString(String[] arr, int a, int b) {
        String temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    private void swapDouble(double[] arr, int a, int b) {
        double temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }
}