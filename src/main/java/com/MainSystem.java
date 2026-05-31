package com;

import java.util.Scanner;

public class MainSystem {
    public static void main(String[] args) {
        ScoreInput scoreInput = new ScoreInput();
        ScoreQuery scoreQuery = new ScoreQuery();
        ScoreStatistic scoreStatistic = new ScoreStatistic();
        Scanner scanner = new Scanner(System.in);

        String systemVersion = "V3.0";
        String systemDeveloper = "第十七小组";
        String systemTip1 = "欢迎使用学生成绩综合管理系统";
        String systemTip2 = "请按照提示进行操作，请勿输入非法内容";
        String systemTip3 = "系统运行中，数据仅在当前会话有效";
        String systemTip4 = "如需退出，请在主菜单输入数字 0";

        System.out.println("==================================================");
        System.out.println("          学生成绩综合管理系统 ");
        System.out.println("              十七组");
        System.out.println("==================================================");
        System.out.println(systemTip1);
        System.out.println("系统支持：成绩录入、多条件查询、成绩统计、排名排序、不及格名单");
        System.out.println("课程包含：Java、Python、English 三门科目");
        System.out.println("最大存储：100 名学生信息");
        System.out.println("操作方式：根据菜单输入对应数字编号");
        System.out.println(systemTip2);
        System.out.println(systemTip3);
        System.out.println(systemTip4);
        System.out.println("==================================================");

        while (true) {
            System.out.println("\n==================== 系统主菜单 ====================");
            System.out.println("【1】学生成绩录入");
            System.out.println("【2】学生成绩查询");
            System.out.println("【3】成绩数据统计分析");
            System.out.println("【4】按总分排序展示");
            System.out.println("【5】系统使用帮助");
            System.out.println("【0】退出系统");
            System.out.print("请输入功能编号进行操作：");

            int menuChoice;
            try {
                menuChoice = scanner.nextInt();
            } catch (Exception e) {
                System.out.println("❌ 输入错误！请输入 0-5 之间的数字编号");
                System.out.println("错误原因：您输入的内容不是有效整数");
                System.out.println("解决方法：请重新输入 0 到 5 之间的数字");
                scanner.next();
                continue;
            }

            switch (menuChoice) {
                case 1:
                    System.out.println("\n正在进入成绩录入模块...");
                    System.out.println("模块加载完成，欢迎使用成绩录入功能");
                    scoreInput.startInputScore(scoreQuery);
                    System.out.println("已返回主菜单，可继续其他操作");
                    break;
                case 2:
                    System.out.println("\n正在进入成绩查询模块...");
                    System.out.println("模块加载完成，欢迎使用成绩查询功能");
                    scoreQuery.queryMain(scoreInput);
                    System.out.println("已返回主菜单，可继续其他操作");
                    break;
                case 3:
                    System.out.println("\n正在进入成绩统计模块...");
                    System.out.println("模块加载完成，欢迎使用成绩统计功能");
                    scoreStatistic.statisticMain(scoreInput);
                    System.out.println("已返回主菜单，可继续其他操作");
                    break;
                case 4:
                    System.out.println("\n正在进入成绩排序模块...");
                    System.out.println("模块加载完成，欢迎使用成绩排序功能");
                    scoreStatistic.sortByTotalScore(scoreInput);
                    System.out.println("已返回主菜单，可继续其他操作");
                    break;
                case 5:
                    System.out.println("\n正在加载系统帮助文档...");
                    showSystemHelp();
                    System.out.println("帮助文档查看完毕，已返回主菜单");
                    break;
                case 0:
                    System.out.println("\n==============================================");
                    System.out.println("感谢使用学生成绩综合管理系统");
                    System.out.println("系统已安全保存当前操作日志");
                    System.out.println("所有功能模块已正常关闭");
                    System.out.println("程序即将安全退出，再见！");
                    System.out.println("==============================================");
                    scanner.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("❌ 编号无效，请选择 0~5 之间的选项！");
                    System.out.println("您输入的编号不在系统功能范围内");
                    System.out.println("请查看菜单后重新输入正确编号");
            }
        }
    }

    public static void showSystemHelp() {
        System.out.println("\n========== 系统使用帮助 ==========");
        System.out.println("1. 成绩录入：填写学号、姓名、三门课程成绩");
        System.out.println("2. 输入 -1 返回主菜单");
        System.out.println("3. 输入 -2 可直接跳转到成绩查询");
        System.out.println("4. 成绩查询支持：学号、姓名、全部、不及格名单");
        System.out.println("5. 成绩统计：平均分、最高分、最低分、及格率");
        System.out.println("6. 总分排序：自动按总分排名");
        System.out.println("7. 成绩范围：0~100 有效，学号不可重复");
        System.out.println("8. 系统最多支持存储 100 名学生信息");
        System.out.println("9. 所有操作均有日志记录，便于查看");
        System.out.println("10. 非法输入会被系统自动拦截，不会崩溃");
        System.out.println("11. 录入完成后可直接查询，无需退出");
        System.out.println("12. 所有数据仅在程序运行期间有效");
        System.out.println("13. 关闭程序后，本次录入数据会清空");
        System.out.println("14. 如需长期保存，需使用数据库功能");
        System.out.println("15. 当前版本为课程设计完整版");
        System.out.println("16. 开发环境：IntelliJ IDEA + JDK 8");
        System.out.println("17. 适用场景：班级成绩管理、作业统计");
        System.out.println("==================================");
        System.out.println("帮助说明：认真阅读可提升系统使用效率");
        System.out.println("==================================");
    }
}