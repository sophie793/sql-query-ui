package structure_student_database.structure_student_database_main;

import java.awt.GridLayout;
import java.sql.Connection;
import java.sql.Statement;
import java.sql.DriverManager;
import java.sql.ResultSet;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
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
	
	private final JButton submit_button, get_button;
	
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
				var roll = roll_input.getText();
				var score = score_input.getText();
				var email = email_input.getText();
				var phone_number = phone_number_input.getText();
				stmt.executeUpdate("insert into student (student_name, roll, score) values ('" + name + "'," + roll + "," + score +")");
				stmt.executeUpdate("insert into student_phone values (" + roll +"," + phone_number +")");
				stmt.executeUpdate("insert into student_email values (" + roll + ",'" + email + "')");
				stmt.execute("commit");
				var success_dialog = new JDialog(this);
				success_dialog.add(new JLabel("Success!"));
				success_dialog.setSize(200, 100);
				success_dialog.setVisible(true);
			} catch (Exception e) {
				JDialog err_dialog = new JDialog(this);
				err_dialog.add(new JLabel(e.toString()));
				err_dialog.setResizable(false);
				err_dialog.setSize(300, 100);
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
				err_dialog.add(new JLabel(e.toString()));
				err_dialog.setResizable(false);
				err_dialog.setSize(300, 100);
				err_dialog.setVisible(true);
			}
		});
		add(get_button);
		
		setVisible(true);
	}
	
    public static void main( String[] args )
    {	
    	SwingUtilities.invokeLater(() -> {
    		new App();
    	});
    }
}
