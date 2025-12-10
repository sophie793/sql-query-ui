package structure_student_database.structure_student_database_main;

public class InvalidPhoneNumberException extends Exception {

	/**
	 * 
	 */
	private static final long serialVersionUID = 2388492654514346538L;
	public InvalidPhoneNumberException(String err) {
		super(err);
	}
}
