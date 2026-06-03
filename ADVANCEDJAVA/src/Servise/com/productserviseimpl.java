package Servise.com;

import java.awt.List;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import dao.com.Productdao;
import dao.com.productdaoimpl;
import model.com.product;

public class productserviseimpl implements  Productservise{
	private Productdao pdao;

	   public productserviseimpl() {
		this.pdao = new productdaoimpl();
	   }
	   
	   
	   @Override
		public boolean addNewProduct() {
			Scanner sc=new Scanner(System.in);
			System.out.println("enter pid");
			int pid=sc.nextInt();
			System.out.println("enetr name");
			String nm=sc.next();
			System.out.println("enter qty");
			int qty=sc.nextInt();
			System.out.println("enter price");
			double pr=sc.nextDouble();
			System.out.println("enetr mfg date (dd/mm/yyyy)");
			String dt=sc.next();
			LocalDate ldt=LocalDate.parse(dt,DateTimeFormatter.ofPattern("dd/MM/yyyy"));
			product p=new product(pid,nm,qty,pr,ldt);
			return pdao.saveProduct(p);
			
		}


	   @Override
	   public boolean deleteById(int pid) {
		// TODO Auto-generated method stub
		return false;
	   }


	   @Override
	   public boolean modifyById(int pid, int qty, double pr) {
		// TODO Auto-generated method stub
		return false;
	   }


	   @Override
	   public List getAllSortedByName() {
		// TODO Auto-generated method stub
		return null;
	   }


	   @Override
	   public Object getById(int id) {
		// TODO Auto-generated method stub
		return null;
	   }

}
