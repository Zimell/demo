module com.example.demo11 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.naming;
    requires jakarta.persistence;
    requires org.hibernate.orm.core;

    opens com.example.demo11 to javafx.fxml, org.hibernate.orm.core;
    exports com.example.demo11;
    exports com.example.demo11.util;
    opens com.example.demo11.util to javafx.fxml, org.hibernate.orm.core;
    exports com.example.demo11.model;
    opens com.example.demo11.model to javafx.fxml, org.hibernate.orm.core;
    exports com.example.demo11.controller;
    opens com.example.demo11.controller to javafx.fxml, org.hibernate.orm.core;
    exports com.example.demo11.service;
    opens com.example.demo11.service to javafx.fxml, org.hibernate.orm.core;
}