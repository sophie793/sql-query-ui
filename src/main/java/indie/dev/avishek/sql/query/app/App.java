/*  Copyright (C) 2026 Avishek Gorai <avishek3@myyahoo.com>

    sql-database-query-ui is free software: you can redistribute it and/or modify
    it under the terms of the GNU General Public License as published by
    the Free Software Foundation, either version 3 of the License, or
    (at your option) any later version.

    sql-database-query-ui is distributed in the hope that it will be useful,
    but WITHOUT ANY WARRANTY; without even the implied warranty of
    MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
    GNU General Public License for more details.

    You should have received a copy of the GNU General Public License
    along with sql-database-query-ui.  If not, see <https://www.gnu.org/licenses/>.
*/

package indie.dev.avishek.sql.query.app;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;

public class App extends JFrame {
    public App() {
        super("SQL Query UI");
        this.setSize(300, 300);
        this.setDefaultCloseOperation(App.EXIT_ON_CLOSE);
        this.add(new OperationsTabbedPane());
        this.setVisible(true);
    }
    
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            new App();
        });
    }
}