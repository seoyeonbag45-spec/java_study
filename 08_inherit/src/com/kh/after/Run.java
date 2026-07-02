
public class Run {

	public static void main(String[] args) {
	
	CreditCardPay card = new CreditCardPay("카드 결제", 10000,"123-123",0);
	

	card.processPay();
	card.getPayAmount();
	card.getCardNumber();
	
	
	PaymentMethod pm1 = new CreditCardPay();
			PaymentMethod pm2 = new PointPay();
			//=> 업캐스팅 : 클래스 간 형병환. 자식 객체가 부모 타입으로 클래스형 변환
			//상속 관계라서 가능
			//[1] 자바에서 상속 관계는 'IS-A 관계' 성립
			//[2]자식 인스턴스 (객체) 는 힙 메모리에 생성 시 부모의 멤버공간 항상 내포
			//[3] 따라서 컴파일러 부모타입 참조변수로 자식 인스턴스를 가리키는 것을 '타입안전'하다고 판단
			//[4] 이 변환은 형병환 연산자를 생략할 수 있는 '자동 형병환'으로 처리된다.
			
			pm1.processPay();//컴파일러는 해당 메소드가 paymentMethod 클래스에 존재하기 때문에 문제 없는 것으로 판단
			// => 동적 바인딩
			//  : 컴파일 단계에서는 참조 타입의 메소드와 연결(정적 바인딩)되지만,
			// 실행 단계에서는 실제 힙 영역에 잇는인스턴스의 오버라이딩 규격을 확인하고
			// 부모의 메소드가 아닌 자식의 오버라이딩된 메소드가 최종 호출되는 것
		
			//* 부모 타입의 객체 배열 선언. 자식 객체들로 구성
			
			// - 배열 생성 : PaymentMethod 크기가 3인 배열
			PaymentMethod[] arr = new PaymentMethod[3];
			
			arr[0] = new CreditCardPay();
			arr[1] = new PointPay();
			arr[2] = new CreditCardPay();
			
			for(int i=0; i<arr.length; i++) {
				arr[i].processPay();
				//=> arr[i] : PaymentMethod 타입의 참조변수
				// .processPay() : 각 자식 타입에서 재정의된 메소드 내용이 실행 (동적 바인딩)
				
				
			}
			//* 다운 캐스팅 : 업캐스팅 : 업캐스팅으로 인해 제한된 자식 고유의 기능을 사용하기 위해, 자식 타입으로 강제로 형변환된 것
			// => 자식 타입으로의 변환은 힙 메모리에 해당 영역이 존재하는 지 컴파일러가 확신할 수 없으므로,
			// 반드시 명시적 형변환(강제 형변환)을 통해 처리한다. -> 형변환 연산자 : (자식 클래스명) 참조변수
			// 잘못된 타입으로 강제 변환시 ClassCastException 오류가 발생
			//   instanceof 연산자로 실제 객체 타입을 검증한 후 안전하게 다운 캐스팅 할 수 있다.
			
			//카드 결제 방식 => 카드 번호 출력
			//포인트 결제 방식 => 포인트 점수 출력
			for(int i=0; i<arr.length; i++) {
				//참조변수 instanceof 확인 할 타입(자식클래스명) : boolean
			if(arr[i] instanceof CreditCardPay) {
				String cardNumber = ((creditCardPay)arr[i]).getCardNumber();
				
				System.out.println("카드 번호는.."+ cardNumber);
			}else if(arr[i]instance PointPay) {
				int point = ((pointPay)arr[i]).getMyPoint();
				System.out.println("포인트 점수는 ..."+ point);
			}
			}
			
	}

}
