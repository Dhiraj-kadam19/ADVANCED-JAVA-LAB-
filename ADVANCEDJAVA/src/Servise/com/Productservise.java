package Servise.com;

import java.awt.List;

public interface Productservise<Product> {

	boolean addNewProduct();

	boolean deleteById(int pid);

	boolean modifyById(int pid, int qty, double pr);

	List getAllSortedByName();

	<Product> Product getById(int id);

	List getAll();


}
