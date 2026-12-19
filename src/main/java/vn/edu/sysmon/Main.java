package vn.edu.sysmon;

/**
 * Điểm vào duy nhất của chương trình (khung sườn).
 *
 * <pre>
 * java -jar target/sysmon.jar agent   --port 9001 --name may-A --token abc123
 * java -jar target/sysmon.jar monitor --config agents.txt
 * </pre>
 *
 * <p>Giai đoạn khung sườn: lớp này chỉ in hướng dẫn sử dụng. Phần chọn vai trò và
 * khởi động agent/monitor sẽ được cài theo Issue của TV2.
 */
public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        if (args.length == 0) {
            printUsage();
            System.exit(2);
            return;
        }
        switch (args[0]) {
            case "-h", "--help", "help" -> printUsage();
            case "agent" -> System.out.println("Vai trò agent: chưa cài đặt (khung sườn)");
            case "monitor" -> System.out.println("Vai trò monitor: chưa cài đặt (khung sườn)");
            default -> {
                System.err.println("Vai trò không hợp lệ: " + args[0]);
                printUsage();
                System.exit(2);
            }
        }
    }

    private static void printUsage() {
        System.out.println("""
                SysMon — Hệ thống giám sát sức khỏe máy chủ qua TCP/UDP

                Cách dùng:
                  java -jar target/sysmon.jar agent   --port 9001 --name may-A --token abc123
                  java -jar target/sysmon.jar monitor --config agents.txt
                """);
    }
}
