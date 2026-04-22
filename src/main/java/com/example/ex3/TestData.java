package com.example.ex3;

import com.example.ex3.model.entity.Prescription;
import com.example.ex3.model.entity.PrescriptionDetail;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class TestData {

    @Bean
    public CommandLineRunner test(SessionFactory sessionFactory) {
        return args -> {
            Session session = sessionFactory.openSession();
            session.beginTransaction();

            // Tạo đơn thuốc
            Prescription p = new Prescription();
            p.setPatientName("Nguyen Van A");

            // Tạo chi tiết
            PrescriptionDetail d1 = new PrescriptionDetail();
            d1.setMedicineName("Paracetamol");
            d1.setQuantity(2);
            d1.setPrescription(p);

            PrescriptionDetail d2 = new PrescriptionDetail();
            d2.setMedicineName("Vitamin C");
            d2.setQuantity(1);
            d2.setPrescription(p);

            p.setDetails(List.of(d1, d2));

            session.save(p);

            session.getTransaction().commit();
            session.close();

            System.out.println("done");
        };
    }
}