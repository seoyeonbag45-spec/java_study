package after;

public class Controller {
	private  model model;
	
	public Controller() {
		this.model = new model();
		
	}
	public String getInfo() {
		if(model != null) {
			return "이름 :" + model.getName();
		}else {
			
		}
		return "정보가 없습니다";
	}

}
