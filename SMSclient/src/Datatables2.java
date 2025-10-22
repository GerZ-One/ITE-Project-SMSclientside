import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


public class Datatables2 {
    String[] headers = {"Subject Code", "Subject", "Subject Teacher", "Unit", "Grades", "Status"};
    
    Object[][] StudentGrades = {
            {"MS102" , "Quantitative Methods with Modelling Simulation" , "Eizea Rebollido" , "3" ,"98" ,"Passed"},
            {"CC104" , "Data Structures And Algorithms" , "Kim Julius Marin" , "3" ,"97" ,"Passed"},
            {"HCI101" , "Introduction To Human Computer Interaction" , "Rosauro Villalon" , "3" ,"89" ,"Passed"},
            {"IPT101" , "Integrative Programming And Technologies 1" , "Rogie Montoya" , "3" ,"90" ,"Passed"},
            {"NET101" , "Networking 1" , "Enrico Pineda" , "3" ,"89" ,"Passed"},
            {"ITE1" , "	IT ELECTIVE 1 (Web Fundamental)" , "Sheryl Flororita" , "3" ,"94" ,"Passed"},
            {"SOSLIT" , "Sosyedad at Literatura" , "James Bataller" , "3" ,"90" ,"Passed"},
            {"PE3" , "Individual and Dual Sports" , "Eugene Gongora" , "2" ,"91" ,"Passed"},           
        };    
    
    
    public void fetchAllData(JTable table) {
            DefaultTableModel model = new DefaultTableModel (headers, 0);
            
//            Object[] row = {"1111" , "2222" , "3333" , "3" ,"99" ,"Passed"};
            
            for(Object[] row : StudentGrades){               
            model.addRow(row);           
            }
            table.setModel(model);
    }
    
  
   
}
