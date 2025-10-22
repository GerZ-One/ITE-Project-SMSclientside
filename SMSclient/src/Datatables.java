import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;


public class Datatables {
    String[] headers = {"Subject Code", "Subject", "Subject Teacher", "Unit", "Grades", "Status"};
    
    Object[][] StudentGrades = {
            {"ITE2" , "IT Elective 2" , "Romel Cabiling" , "3" ,"99" ,"Passed"},
            {"Web102" , "Web Development 2" , "Mari Laynesa" , "3" ,"98" ,"Passed"},
            {"GE9" , "The Life and Works of Jose Rizal" , "Fernando Velez" , "3" ,"90" ,"Passed"},
            {"DM102" , "Financial Management" , "Melfer Abrogana" , "3" ,"89" ,"Passed"},
            {"SIA101" , "System Integration and Architecture 1" , "Kris Villaflores" , "3" ,"90" ,"Passed"},
            {"CC105" , "Information Management" , "Bianca Turing" , "3" ,"95" ,"Passed"},
            {"NET102" , "Networking 2" , "Aldrine De Guzman" , "3" ,"89" ,"Passed"},
            {"PE4" , "Team Sports" , "Arnel Fernando" , "2" ,"89" ,"Passed"},           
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
