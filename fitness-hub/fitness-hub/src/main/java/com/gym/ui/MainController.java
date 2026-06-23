package com.gym.ui;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.text.Text;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.net.URL;
import java.util.ResourceBundle;

public class MainController implements Initializable {

    private static final Logger logger = LoggerFactory.getLogger(MainController.class);

    // 侧边导航按钮
    @FXML private Button btnMember;
    @FXML private Button btnCoach;
    @FXML private Button btnCourse;
    @FXML private Button btnPlan;
    @FXML private Button btnLog;
    @FXML private Button btnPhysical;
    @FXML private Button btnFitnessTest;

    // 页面标题、统计数字
    @FXML private Text pageTitle;
    @FXML private Text labMemberCount;
    @FXML private Text labCoachCount;
    @FXML private Text labCourseCount;
    @FXML private Text labLogCount;

    // 主表格
    @FXML private TableView<?> mainTable;

    @Override
    public void initialize(URL url, ResourceBundle resourceBundle) {
        logger.info("主界面控制器初始化完成");
    }
}