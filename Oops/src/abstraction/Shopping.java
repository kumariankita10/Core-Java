package abstraction;

 class Shopping implements Men,Women,Kids {
	 @Override 
	 public void login() {
		 System.out.println("Logging done");
		 
	 }
	 @Override 
	 public void formals() {
		 System.out.println("shirt pant");
	 }
	 @Override 
	 public void western() {
		 System.out.println("top");
	 }
	 @Override 
	 public void toy() {
		 System.out.println("car");
	 }
	 
	 

}
