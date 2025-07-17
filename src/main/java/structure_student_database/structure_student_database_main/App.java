package structure_student_database.structure_student_database_main;

import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.Statement;
import java.util.regex.Pattern;
import java.sql.DriverManager;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;
import javax.swing.SwingUtilities;

/**
 * Hello world!
 *
 */
public class App 
extends JFrame
{
	private static final long serialVersionUID = 2020448805542746010L;

	private final JTextField name_input,
							 email_input,
							 roll_input,
							 phone_number_input,
							 score_input;
	
	private final JButton submit_button, get_button, update_button, delete_button, clear_button;
	
	App()
	{	
		super("Structure Student Database");
		
		var user = "avigo";
		var pass = "1234567890";
		setResizable(false);
		setLayout(new GridLayout(0, 2));
		setSize(400, 400);
		
		add(new JLabel("Name"));
		name_input = new JTextField();
		add(name_input);
		
		add(new JLabel("Roll"));
		roll_input = new JTextField();
		add(roll_input);
		
		add(new JLabel("Email"));
		email_input = new JTextField();
		add(email_input);
		
		add(new JLabel("Phone number"));
		phone_number_input = new JTextField();
		add(phone_number_input);
		
		add(new JLabel("Score"));
		score_input = new JTextField();
		add(score_input);
		
		submit_button = new JButton("Submit");
		
		submit_button.addActionListener((action_event) -> {
			try (
					Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/college", user, pass);
					Statement stmt = conn.createStatement();
			) {
				var name = name_input.getText();
				validate_name(name);
				var roll = roll_input.getText();
				var score = score_input.getText();
				var email = email_input.getText();
				validate_email(email);
				var phone_number = phone_number_input.getText();
				validate_phone(phone_number);
				stmt.executeUpdate("insert into student (student_name, roll, score) values ('" + name + "'," + roll + "," + score +")");
				stmt.executeUpdate("insert into student_phone values (" + roll +"," + phone_number +")");
				stmt.executeUpdate("insert into student_email values (" + roll + ",'" + email + "')");
				stmt.execute("commit");
				var success_dialog = new JDialog(this);
				success_dialog.setTitle("Success");
				success_dialog.add(new JLabel("Success!"));
				success_dialog.setSize(200, 100);
				success_dialog.setVisible(true);
			} catch (Exception e) {
				JDialog err_dialog = new JDialog(this);
				err_dialog.setTitle("Error");
				err_dialog.add(new JLabel(e.getMessage()));
				err_dialog.setSize(500, 100);
				err_dialog.setVisible(true);
			}
		});
		add(submit_button);
		
		get_button = new JButton("Retrieve");
		get_button.addActionListener((action_event) -> {
			try (
					Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/college", user, pass);
					Statement stmt = conn.createStatement();
			) {
				var roll = roll_input.getText(); 
				ResultSet rset = stmt.executeQuery("select student_name, score from student where roll =" + roll);
				rset.next();
				name_input.setText(rset.getString("student_name"));
				score_input.setText(rset.getString("score"));
				rset = stmt.executeQuery("select phone_number from student_phone where roll =" + roll);
				rset.next();
				phone_number_input.setText(rset.getString("phone_number"));
				rset = stmt.executeQuery("select email from student_email where roll =" + roll);
				rset.next();
				email_input.setText(rset.getString("email"));
			} catch (Exception e) {
				JDialog err_dialog = new JDialog(this);
				err_dialog.setTitle("Error");
				err_dialog.add(new JLabel(e.getMessage()));
				err_dialog.setSize(500, 100);
				err_dialog.setVisible(true);
			}
		});
		add(get_button);
		
		update_button = new JButton("Update");
		update_button.addActionListener((action) -> {
			try (
					Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/college", user, pass);
					Statement stmt = conn.createStatement();
			) {
				var roll = roll_input.getText(); 

				if (!name_input.getText().isEmpty()) {
					validate_name(name_input.getText());
					stmt.executeUpdate("update student set student_name = '" + name_input.getText() + "' where roll = " + roll);
					stmt.execute("commit");
				}
				else if (!score_input.getText().isEmpty()) {
					stmt.executeUpdate("update student set score = " + score_input.getText() + " where roll = " + roll);
					stmt.execute("commit");
				} 
				else if (!email_input.getText().isEmpty()) {
					validate_email(email_input.getText());
					stmt.executeUpdate("update student_email set email = '" + email_input.getText() + "' where roll = " + roll);
					stmt.execute("commit");
				}
				else if (!phone_number_input.getText().isEmpty()) {
					validate_phone(phone_number_input.getText());
					stmt.executeUpdate("update student_phone set phone_number = " + phone_number_input.getText() + " where roll = " + roll);
					stmt.execute("commit");
				}
				
				var success_dialog = new JDialog(this);
				success_dialog.setTitle("Success");
				success_dialog.setSize(500, 100);
				success_dialog.add(new JLabel("Update Succcess!"));
				success_dialog.setVisible(true);
			} catch (Exception e) {
				JDialog err_dialog = new JDialog(this);
				err_dialog.setTitle("Error");
				err_dialog.add(new JLabel(e.getMessage()));
				err_dialog.setSize(500, 100);
				err_dialog.setVisible(true);
			}
		});
		add(update_button);
		
		delete_button = new JButton("Delete");
		delete_button.addActionListener((action) -> {
			try (
					Connection conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/college", user, pass);
					Statement stmt = conn.createStatement();
			) {
				var roll = roll_input.getText();
				stmt.executeUpdate("delete from student where roll = " + roll);
				stmt.execute("commit");
				var success_dialog = new JDialog(this);
				success_dialog.setTitle("Success");
				success_dialog.setSize(500, 100);
				success_dialog.add(new JLabel("Deleted!"));
				success_dialog.setVisible(true);
			} catch (Exception e) {
				JDialog err_dialog = new JDialog(this);
				err_dialog.setTitle("Error");
				err_dialog.add(new JLabel(e.getMessage()));
				err_dialog.setSize(500, 100);
				err_dialog.setVisible(true);
			}
		});
		add(delete_button);
		
		clear_button = new JButton("Clear");
		clear_button.addActionListener((action) -> {
			name_input.setText("");
			email_input.setText("");
			roll_input.setText("");
			phone_number_input.setText("");
			score_input.setText("");
		});
		add(clear_button);
		
		setVisible(true);
	}
	
    private void validate_phone(String phone_number) throws InvalidPhoneNumberException {
    	if (!Pattern.compile("^\\d{10}$").matcher(phone_number).matches())
    		throw new InvalidPhoneNumberException("Phone number is invalid!");
	}

	private void validate_email(String email) throws InvalidEmailException {
		if (!Pattern.compile("^(.+)@(\\S+)$").matcher(email).matches())
			throw new InvalidEmailException("Email is invalid!");
		
	}

	private void validate_name(String name) throws InvalidStudentNameException {
		if (name.split(" ").length < 2)
			throw new InvalidStudentNameException("Name is invalid!");
	}

	public static void main( String[] args )
    {	
    	SwingUtilities.invokeLater(() -> new App());
    }
}
