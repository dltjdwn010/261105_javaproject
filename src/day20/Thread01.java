package day20;

public class Thread01 {

	public static void main(String[] args) {
		// Thread(쓰레드) : 실제 작업을 수행하는 단위
		/* - 프로그램이 실행이 되면  OS로 부터 메모를 할당 받아 process 의 상태가 됨.
		 * - process 안에 작은 작업단위 thread 단위로 실제 작업을 수행
		 * - thread 는 실제 CPU 가 작업을 처리하는 단위
		 * - multi-thread : 여러개의 스레드가 동시에 수행되는 프로그램
		 * - CPU는 시간을 잘게 쪼개서 thread 를 번갈아 수행함 (시분할 처리)
		 * - 사용자 입장에서는 동시에 처리되는 듯한 효과를 가지게 됨.
		 * - 스레드는 각자 자신의 작업영역(수행공간) - context
		 * - 공유된 자원 (자바에서는 - static)이 있음.
		 * - 여러 스레드가 그 공유된 자원을 서로 사용하려고 경쟁이 발생함
		 * - 그 경쟁구역을 임계영역(critical section)이라 함
		 * - 임계영역에서 공유자원 경쟁의 충돌 (교착상태 : deadlock)이 발생하지 않도록 잘 처리ㅐ
		 * - 동기화(순차처리)를 구현하여 충돌 막을 수 있음.
		 * - 스레드의 상태 변환
		 * - 생성(new) -> 준비(runnable) ->  실행 (running) ->
		 * 	 대기(waiting / blocked) -> 실행(running) -> 종료(terminated)
		 * */
		/* Thread 를 구현 방법 2가지
		 * 1. Thread 클래스를 상속하여 만들기
		 * 2. runnable 인터페이스를 구현하여 만들기
		 * 자바는 다중 상속을 허용하지 않기 때문에
		 * 만약 클래스가 다른 클래스를 이미 상속 중이라면...
		 * 인터페이스를 구현하여 사용
		 * */
		System.out.println("main() >"+Thread.currentThread().getName());
		 MyThread th = new MyThread();
		 // run 메서드를 실행 => start() 호출
		 th.start();
		 // th.run() X => th.start() O
		 MyThread th2 = new MyThread();
		 th2.start();
		 
		 System.out.println("메인 종료");
	}

}
class MyThread extends Thread{

	// run() : 메서드 구현해서 사용
	@Override
	public void run() {
		// 1~20000 까지 반복 출력하는 구문 실행
		// getName() : 상속받은 스레드 이름
		for(int i=1;i<=2000;i++) {
			System.out.println(i+". thread > "+getName());
		}
	}
	
}