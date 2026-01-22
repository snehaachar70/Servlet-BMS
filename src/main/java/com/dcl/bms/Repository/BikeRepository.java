package com.dcl.bms.Repository;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.EntityTransaction;
import javax.persistence.Persistence;

import com.dcl.bms.model.Bike;

public class BikeRepository {

	 static EntityManagerFactory emf = Persistence.createEntityManagerFactory("mysql-config");

	public static void saveBike(Bike bike) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();
		et.begin();
		em.persist(bike);
		et.commit();
		em.close();
	}

	public  static void updateBike(Bike bike) {

		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();
		em.merge(bike);
		et.commit();
		em.close();
	}

	public static  void deleteBike(int id) {
		EntityManager em = emf.createEntityManager();
		EntityTransaction et = em.getTransaction();

		et.begin();
		Bike bike = em.find(Bike.class, id);
		if (bike != null) {
			em.remove(bike);
		} else {
			System.err.println("Bike not Found!");
		}
		et.commit();
		em.close();
	}

	public  static List<Bike> findAll() {
		EntityManager em = emf.createEntityManager();
		List<Bike> list = em.createQuery("from Bike").getResultList();
		em.close();
		return list;

	}

}
