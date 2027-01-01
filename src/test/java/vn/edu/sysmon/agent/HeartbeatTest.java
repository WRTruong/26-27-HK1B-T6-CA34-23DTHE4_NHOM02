package vn.edu.sysmon.agent;

import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import vn.edu.sysmon.protocol.Protocol;

/**
 * Kiểm tra HeartbeatSender UDP: định dạng gói, chu kỳ 2 giây, gửi tới IP của từng monitor,
 * cổng mặc định 9009, chưa có monitor thì không gửi và stop() ngừng gửi.
 *
 * <p>Không dùng thư viện test ngoài (JUnit sẽ là dependency thứ hai), nên đây là lớp có
 * main(). Chạy sau khi build:
 * <pre>
 * mvn -q package
 * java -cp "target/classes;target/test-classes" vn.edu.sysmon.agent.HeartbeatTest
 * </pre>
 * (trên Linux/macOS dùng dấu ':' thay cho ';')
 */
public final class HeartbeatTest {

    private static final String AGENT_ID = "may-T";
    private static final int RECEIVE_TIMEOUT_MS = 4000;

    private HeartbeatTest() {
    }

    public static void main(String[] args) throws Exception {
        testDefaultPortIs9009();
        testValidPayloadAndTimestamp();
        testIntervalIsTwoSeconds();
        testTwoMonitorsOnSamePort();
        testNoPeersNoPackets();
        testStopStopsSending();
        System.out.println("OK: heartbeat UDP đúng định dạng, cổng mặc định 9009, chu kỳ 2 s, "
                + "gửi tới từng IP monitor, chưa có monitor thì không gửi, stop() ngừng gửi");
    }

    /** Constructor mặc định dùng đúng cổng UDP 9009 và chu kỳ 2 s theo Protocol. */
    private static void testDefaultPortIs9009() {
        if (Protocol.DEFAULT_HEARTBEAT_PORT != 9009) {
            fail("cổng heartbeat mặc định phải là 9009, nhận được " + Protocol.DEFAULT_HEARTBEAT_PORT);
        }
        if (Protocol.HEARTBEAT_INTERVAL_MS != 2000L) {
            fail("chu kỳ heartbeat phải là 2000 ms, nhận được " + Protocol.HEARTBEAT_INTERVAL_MS);
        }
        HeartbeatSender sender = new HeartbeatSender(AGENT_ID, Collections::emptyList);
        try {
            if (sender.port() != 9009) {
                fail("HeartbeatSender mặc định phải gửi tới cổng 9009, nhận được " + sender.port());
            }
        } finally {
            sender.stop();
        }
        System.out.println("Cổng mặc định: 9009, chu kỳ: 2000 ms");
    }

    /** Gói nhận được có dạng "HEARTBEAT <agentId> <ts>" với ts là thời điểm gửi (ms). */
    private static void testValidPayloadAndTimestamp() throws Exception {
        try (DatagramSocket monitor = listen(InetAddress.getLoopbackAddress(), 0)) {
            int port = monitor.getLocalPort();
            HeartbeatSender sender = new HeartbeatSender(AGENT_ID,
                    () -> List.of(InetAddress.getLoopbackAddress()), port);
            long before = System.currentTimeMillis();
            sender.start();
            try {
                DatagramPacket packet = receive(monitor);
                long after = System.currentTimeMillis();
                String payload = payload(packet);
                String[] parts = payload.trim().split("\\s+");
                if (parts.length != 3) {
                    fail("gói phải có 3 phần HEARTBEAT <agentId> <ts>, nhận được: " + payload);
                }
                if (!"HEARTBEAT".equals(parts[0])) {
                    fail("tiền tố gói phải là HEARTBEAT, nhận được: " + parts[0]);
                }
                if (!AGENT_ID.equals(parts[1])) {
                    fail("agentId phải là " + AGENT_ID + ", nhận được: " + parts[1]);
                }
                long ts;
                try {
                    ts = Long.parseLong(parts[2]);
                } catch (NumberFormatException e) {
                    fail("ts phải là số mili giây, nhận được: " + parts[2]);
                    return;
                }
                if (ts < before || ts > after) {
                    fail("ts phải nằm trong khoảng [" + before + ", " + after + "], nhận được " + ts);
                }
                System.out.println("Gói đúng định dạng: " + payload.trim());
            } finally {
                sender.stop();
            }
        }
    }

    /** 3 gói liên tiếp cách nhau khoảng 2 s (cho phép sai số do lập lịch của hệ điều hành). */
    private static void testIntervalIsTwoSeconds() throws Exception {
        try (DatagramSocket monitor = listen(InetAddress.getLoopbackAddress(), 0)) {
            int port = monitor.getLocalPort();
            HeartbeatSender sender = new HeartbeatSender(AGENT_ID,
                    () -> List.of(InetAddress.getLoopbackAddress()), port);
            sender.start();
            try {
                long[] receivedAt = new long[3];
                for (int i = 0; i < receivedAt.length; i++) {
                    receive(monitor);
                    receivedAt[i] = System.currentTimeMillis();
                }
                long interval = Protocol.HEARTBEAT_INTERVAL_MS;
                for (int i = 1; i < receivedAt.length; i++) {
                    long delta = receivedAt[i] - receivedAt[i - 1];
                    if (delta < interval - 500L || delta > interval + 700L) {
                        fail("khoảng cách gói thứ " + i + " phải khoảng " + interval
                                + " ms, nhận được " + delta + " ms");
                    }
                }
                System.out.println("Chu kỳ: " + (receivedAt[1] - receivedAt[0]) + " ms, "
                        + (receivedAt[2] - receivedAt[1]) + " ms");
            } finally {
                sender.stop();
            }
        }
    }

    /**
     * 2 monitor cùng cổng nhưng khác IP (127.0.0.1 và 127.0.0.2): mỗi monitor nhận được gói.
     * Địa chỉ null trong danh sách bị bỏ qua, không gây lỗi.
     */
    private static void testTwoMonitorsOnSamePort() throws Exception {
        InetAddress loopback1 = InetAddress.getByName("127.0.0.1");
        InetAddress loopback2 = InetAddress.getByName("127.0.0.2");
        try (DatagramSocket monitor1 = listen(loopback1, 0)) {
            int port = monitor1.getLocalPort();
            try (DatagramSocket monitor2 = listen(loopback2, port)) {
                HeartbeatSender sender = new HeartbeatSender(AGENT_ID,
                        () -> Arrays.asList(loopback1, null, loopback2), port);
                sender.start();
                try {
                    DatagramPacket p1 = receive(monitor1);
                    DatagramPacket p2 = receive(monitor2);
                    if (!payload(p1).trim().startsWith("HEARTBEAT " + AGENT_ID + " ")) {
                        fail("monitor 1 nhận sai gói: " + payload(p1).trim());
                    }
                    if (!payload(p2).trim().startsWith("HEARTBEAT " + AGENT_ID + " ")) {
                        fail("monitor 2 nhận sai gói: " + payload(p2).trim());
                    }
                    System.out.println("2 monitor (127.0.0.1, 127.0.0.2) cùng cổng: cả hai đều nhận gói");
                } finally {
                    sender.stop();
                }
            }
        }
    }

    /** Chưa có monitor (danh sách rỗng) thì không gửi gói nào; có monitor thì gửi ở chu kỳ sau. */
    private static void testNoPeersNoPackets() throws Exception {
        try (DatagramSocket monitor = listen(InetAddress.getLoopbackAddress(), 0)) {
            int port = monitor.getLocalPort();
            AtomicReference<List<InetAddress>> peers = new AtomicReference<>(Collections.emptyList());
            HeartbeatSender sender = new HeartbeatSender(AGENT_ID, peers::get, port);
            sender.start();
            try {
                long waitStart = System.currentTimeMillis();
                boolean gotPacket = tryReceive(monitor, 2500);
                long waited = System.currentTimeMillis() - waitStart;
                if (gotPacket) {
                    fail("không có monitor thì không được gửi gói nào");
                }
                if (waited < 2300L) {
                    fail("phải chờ đủ ~2,5 s mới kết luận không có gói, chỉ chờ " + waited + " ms");
                }
                peers.set(List.of(InetAddress.getLoopbackAddress()));
                receive(monitor);
                System.out.println("Chưa có monitor: không gửi gói trong " + waited
                        + " ms; có monitor: gửi ở chu kỳ kế tiếp");
            } finally {
                sender.stop();
            }
        }
    }

    /** stop() thì ngừng gửi hẳn; gọi stop() lần 2 không lỗi. */
    private static void testStopStopsSending() throws Exception {
        try (DatagramSocket monitor = listen(InetAddress.getLoopbackAddress(), 0)) {
            int port = monitor.getLocalPort();
            HeartbeatSender sender = new HeartbeatSender(AGENT_ID,
                    () -> List.of(InetAddress.getLoopbackAddress()), port);
            sender.start();
            receive(monitor);
            sender.stop();
            sender.stop();
            // Xả các gói đã gửi trước khi stop() (có thể còn nằm trong hàng đợi của hệ điều hành)
            while (tryReceive(monitor, 300)) {
                // bỏ gói cũ
            }
            // Sau 2,5 s (hơn 1 chu kỳ) không được có thêm gói nào
            if (tryReceive(monitor, 2500)) {
                fail("stop() xong vẫn gửi gói");
            }
            System.out.println("stop(): đã ngừng gửi, gọi lại lần 2 không lỗi");
        }
    }

    // ------------------------------------------------------------------
    // Tiện ích
    // ------------------------------------------------------------------

    /** Mở socket UDP nhận heartbeat trên một IP và cổng chỉ định (cổng 0 = tự lấy cổng trống). */
    private static DatagramSocket listen(InetAddress address, int port) throws IOException {
        DatagramSocket socket = new DatagramSocket(new InetSocketAddress(address, port));
        socket.setSoTimeout(RECEIVE_TIMEOUT_MS);
        return socket;
    }

    private static DatagramPacket receive(DatagramSocket socket) throws IOException {
        byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        try {
            socket.receive(packet);
        } catch (SocketTimeoutException e) {
            fail("không nhận được gói heartbeat trong " + RECEIVE_TIMEOUT_MS + " ms");
        }
        return packet;
    }

    private static boolean tryReceive(DatagramSocket socket, int timeoutMs) throws IOException {
        byte[] buffer = new byte[1024];
        DatagramPacket packet = new DatagramPacket(buffer, buffer.length);
        socket.setSoTimeout(timeoutMs);
        try {
            socket.receive(packet);
            return true;
        } catch (SocketTimeoutException e) {
            return false;
        } finally {
            socket.setSoTimeout(RECEIVE_TIMEOUT_MS);
        }
    }

    private static String payload(DatagramPacket packet) {
        return new String(packet.getData(), packet.getOffset(), packet.getLength(),
                StandardCharsets.UTF_8);
    }

    private static void fail(String message) {
        System.err.println("THẤT BẠI: " + message);
        System.exit(1);
    }
}
