import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class ToDoApp {
    public static void main(String[] args) {
        ArrayList<String> tasks = new ArrayList<>();
        ArrayList<Boolean> doneFlags = new ArrayList();
        Scanner scanner = new Scanner(System.in);


        while(true) {
            System.out.println("1.タスクの追加");
            System.out.println("2.タスクの表示");
            System.out.println("3.タスクの削除");
            System.out.println("4.タスクの完了");
            System.out.println("5.タスクの保存");
            System.out.println("6.終了");
            System.out.println("-------------");
            System.out.print("番号を入力してください：");
            int i = scanner.nextInt();
                    if (i == 1) {
                        System.out.println("タスク追加を選択しました");
                        System.out.print("追加するタスクを入力してください：");
                        String x = scanner.next();
                        tasks.add(x);
                        doneFlags.add(false);
                        System.out.println(x + "をタスクに追加しました！");
                    } else if (i == 2) {
                        System.out.println("タスク表示を選びました");
                        System.out.println("=============");
                        if (tasks.isEmpty()) {
                            System.out.println("表示するタスクはありません");
                        } else {
                            for (int n = 0; n < tasks.size() ; n++) {
                                String check = doneFlags.get(n) ? "[✓]" : "[ ]";
                                System.out.println((n + 1) + "." + check + tasks.get(n));
                            }
                            System.out.println("=============");
                        }
                    } else if (i == 3) {
                        System.out.print("削除したいタスクの番号を入力してください：");
                        int a = scanner.nextInt();
                        int delete = a - 1;
                        if (delete >= 0 && delete < tasks.size()) {
                            tasks.remove(delete);
                            System.out.println("タスクを削除しました!");
                        } else {
                            System.out.println("無効な入力です");
                        }
                    } else if (i == 4) {
                        System.out.println("完了したいタスクを選択してください：");
                        int b = scanner.nextInt();
                        int c = b - 1;
                        if (c >= 0 && c < doneFlags.size()) {
                            doneFlags.set(c, true);
                            System.out.println("選択したタスクを完了にしました！");
                        } else {
                            System.out.println("その番号のタスクは存在しません");
                        }
                    } else if (i == 5 ) {
                      try {
                          FileWriter writer = new FileWriter("tasks.txt");
                          for (int t = 0; t < tasks.size(); t++) {
                              String check = doneFlags.get(t) ? "[✓]" : "[ ] ";
                              writer.write(check + " " + tasks.get(t) + "\n");
                          }
                          writer.close();
                          System.out.println("タスクの保存を終了しました");
                      } catch (IOException e) {
                          System.out.println("保存中にエラーが発生しました");
                      }
                    } else if (i == 6) {
                        System.out.println("終了します");
                        break;
                    } else {
                        System.out.println("無効な入力です");
                    }

        }
    }
}
