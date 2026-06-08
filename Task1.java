public List<LoanAccount> getOverdueLoans(List<LoanAccount> accounts) {
 //   List<LoanAccount> result = null;
 //FIX1:Initialize result as new ArrayList<>() instead of null.
		List<LoanAccount> result = new ArrayList<>();
 //FIX 2: null check to avoid NullPointerException  
 			if (accounts == null) {
 				return result;
 }
    for (LoanAccount account : accounts) {
    	
    	
// FIX 3: Added null check for dueDate before calling .before() because dueDate may be null for restructured accounts.    	
    		if (account.getDueDate() != null &&
                account.getDueDate().before(new Date())) {
            if (account.getOutstandingBalance() > 0) {
                result.add(account);
            }
        }
    }
    return result;
}
 
