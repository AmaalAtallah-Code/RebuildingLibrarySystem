module com.amaal.rebuildinglibrarysystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.persistence;
    requires org.hibernate.orm.core;
    requires java.sql;

    // هذا السطر يسمح لـ JavaFX بالوصول للكنترولر
    opens com.amaal.rebuildinglibrarysystem to javafx.fxml;

    // هذه الأسطر تسمح لـ JavaFX و Hibernate بالوصول للموديل والـ DAO
    opens model to org.hibernate.orm.core, javafx.base;
    opens dao to org.hibernate.orm.core;

    exports com.amaal.rebuildinglibrarysystem;
}