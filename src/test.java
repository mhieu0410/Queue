import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;

public class test {
    public static void main(String[] args) {
        Queue<String> taskQueue = new LinkedList<>();

        taskQueue.add("task1");
        taskQueue.add("task2");
        taskQueue.add("task3");

        System.out.println(taskQueue.peek());

        String firstTask = taskQueue.poll();
        System.out.println("Tac vu duoc xu ly: " + firstTask);
        System.out.println("Hang doi con lai: " + taskQueue);

        Queue<Integer> numberQueue = new PriorityQueue<>();

        numberQueue.offer(5);
        numberQueue.offer(10);
        numberQueue.offer(1);

        System.out.println("Hàng đợi ưu tiên (thứ tự lưu trữ): " + numberQueue);

        Integer first = numberQueue.poll();
        System.out.println("Phan tu co muc do uu tien cao nhat: " + first);

        Integer second = numberQueue.poll();
        System.out.println("Phan tu co muc do uu tien cao hai: " + second);

        System.out.println("Hàng đợi còn lại: " + numberQueue);
    }
}
