public class ReportDAO {

    private DataSource dataSource;

    public List<ReportEntry> fetchMonthlyReport(String accountId,
                                                  int month, int year)
                                                  throws SQLException {

// FIX 1: Use try-with-resources to automatically close Connection and PreparedStatement.
        try (Connection conn = dataSource.getConnection();                    
             PreparedStatement ps = conn.prepareStatement(                   
                 "SELECT * FROM report_entries " +
                 "WHERE account_id = ? AND MONTH(entry_date) = ? " +
                 "AND YEAR(entry_date) = ?"
             )) {

            ps.setString(1, accountId);
            ps.setInt(2, month);
            ps.setInt(3, year);

//FIX 2 : Use try-with-resources for ResultSet to prevent resource leak 
            try (ResultSet rs = ps.executeQuery()) {                          
                List<ReportEntry> entries = new ArrayList<>();

                while (rs.next()) {
                    entries.add(mapRow(rs));
                }
           
                return entries; 
            }
        }
    }
}