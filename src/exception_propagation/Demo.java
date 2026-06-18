package exception_propagation;

public class Demo {
	
	public static void run() throws InterruptedException {
			for (int i = 1; i <= 5; i++) {
				Thread.sleep(2000);
				System.out.println("Run");
			}
			
	}
	public static void start() throws InterruptedException {
				run();
	}
	public static void stop() throws InterruptedException {
			start();	
	}
	public static void main(String[] args) {
		System.out.println("Main starts ...");
		try {
			stop();
		} catch (InterruptedException e) {
			// TODO: handle exception
			System.out.println("Stop method exception ....");
		}
		
	}

}
