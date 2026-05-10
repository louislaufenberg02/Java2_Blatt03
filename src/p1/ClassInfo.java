package p1;

public class ClassInfo {
	//Attribute
	private Object obj;
	
	//Konstruktor
	public ClassInfo(Object obj) {
		this.obj = obj;
	}
	
	//Methoden
	public String getClassName() {
		return obj.getClass().getSimpleName();
	}
	
	public String getFullClassName() {
		return obj.getClass().getName();
	}
	
	public String getPackageName() {
		if (obj.getClass().getPackage() == null) {
			return "Klasse befindet sich in keinem Paket";
		} else {
			return obj.getClass().getPackage().getName();
		}
	}
	
	public boolean isInSamePackage(Object other) {
		
		//(d)
		return this.getPackageName().equals(new ClassInfo(other).getPackageName());
		
		//(c)
//		ClassInfo otherInfo = new ClassInfo(other);
//		
//		return this.getPackageName().equals(otherInfo.getPackageName());
		
		//(c) Deprecated
//		String objPackageName = getPackageName();
//		
//		String otherPackageName;
//		
//		if (other.getClass().getPackage() == null) {
//			otherPackageName = "Klasse befindet sich in keinem Paket";
//		} else {
//			otherPackageName = other.getClass().getPackage().getName();
//		}
//		
//		return objPackageName.equals(otherPackageName);
	}
}
