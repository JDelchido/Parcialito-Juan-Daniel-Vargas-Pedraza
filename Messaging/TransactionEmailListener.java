package com.parcialito.demo.Messaging;

import com.parcialito.demo.Service.EmailService;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class TransactionEmailListener {

    private final EmailService emailService;

    @Value("${app.rabbitmq.queue}")
    private String queueName;

    public TransactionEmailListener(EmailService emailService) {
        this.emailService = emailService;
    }

    @RabbitListener(queues = "${app.rabbitmq.queue}")
    public void handleTransactionEmail(TransactionEmailMessage message) {
        // 🔥 LOGS CLAROS PARA LA CONSOLA DE BACKEND
        System.out.println("==========================================");
        System.out.println("[CONSUMER] Mensaje recibido desde RabbitMQ");
        System.out.println(" Cola       : " + queueName);
        System.out.println(" Transacción: " + message.getTransactionId());
        System.out.println(" Monto      : " + message.getAmount());
        System.out.println(" Estudiante : " + message.getStudentName());
        System.out.println(" Correo     : " + message.getStudentEmail());
        System.out.println(" Cédula     : " + message.getStudentId());
        System.out.println("==========================================");

        // Datos del profesor
        String professorEmail = "ever.blancom@javeriana.edu.co";

        String subject = "Notificación de transacción concretada - Arquitectura de Sistemas";

        StringBuilder body = new StringBuilder();
        body.append("Buen día profesor Ever,\n\n");
        body.append("Le informo respetuosamente que se ha concretado una transacción en el sistema de prueba\n");
        body.append("para la asignatura de Arquitectura de Sistemas.\n\n");
        body.append("Detalles de la transacción:\n");
        body.append(" - ID de transacción: ").append(message.getTransactionId()).append("\n");
        if (message.getAmount() != null) {
            body.append(" - Monto: ").append(message.getAmount()).append("\n");
        }
        body.append("\nDatos del estudiante:\n");
        body.append(" - Nombre completo: ").append(message.getStudentName()).append("\n");
        body.append(" - Correo institucional: ").append(message.getStudentEmail()).append("\n");
        body.append(" - Cédula: ").append(message.getStudentId()).append("\n");
        body.append("\nEste correo fue generado automáticamente desde un microservicio desarrollado ");
        body.append("en Java con Spring Boot como parte del ejercicio de autenticación, ");
        body.append("autorización y envío de notificaciones.\n\n");
        body.append("Cordialmente,\n");
        body.append("Sistema de Transacciones - Microservicios (Prueba de laboratorio)");

        // Aquí se envía el correo
        emailService.sendEmail(professorEmail, subject, body.toString());

        System.out.println("[CONSUMER] Correo enviado al profesor: " + professorEmail);
        System.out.println("==========================================");
    }
}
