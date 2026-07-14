module edu.utng {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    
    exports edu.utng.app;
    opens edu.utng.app to javafx.graphics, javafx.fxml;
    opens edu.utng.controller to javafx.fxml;
    opens edu.utng.model to javafx.base, javafx.fxml;
    opens edu.utng.view to javafx.fxml;
    
    exports edu.utng.model;
    exports edu.utng.dao;
    exports edu.utng.dao.impl;
}
