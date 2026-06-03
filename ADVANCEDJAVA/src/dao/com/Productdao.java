package dao.com;

import model.com.product;

public interface Productdao {

	boolean saveProduct(product p);

	boolean modifybyid(int pid, int qty, double pr);

	boolean modifybyid();

}
