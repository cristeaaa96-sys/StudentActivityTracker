/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package ui;

/**
 *
 * @author HP Elitebook 850 G3
 */
public class MainFrame extends javax.swing.JFrame {

    private int selectedCourseId = -1;
    private int selectedTaskId = -1;
    private int selectedAttendanceId = -1;
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainFrame.class.getName());

    /**
     * Creates new form MainFrame
     */
    public MainFrame() {
        initComponents();

        tblCourses.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Name", "Type", "Day", "Start", "End"}
        ));
        loadCoursesTable();

        tblTasks.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Title", "Course", "type", "Deadline", "Status"}
        ));
        tblTasks.setDefaultRenderer(Object.class, new ui.TaskDeadlineRender());
        loadTasksTable();
        tblTasks.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tblTasks.getSelectedRow();

                if (selectedRow != -1) {
                    selectedTaskId = Integer.parseInt(tblTasks.getValueAt(selectedRow, 0).toString());

                    txtTaskTitle.setText(tblTasks.getValueAt(selectedRow, 1).toString());
                    txtTaskCourse.setText(tblTasks.getValueAt(selectedRow, 2).toString());
                    cmbTaskType.setSelectedItem(tblTasks.getValueAt(selectedRow, 3).toString());
                    txtTaskDeadline.setText(tblTasks.getValueAt(selectedRow, 4).toString());
                    cmbTaskStatus.setSelectedItem(tblTasks.getValueAt(selectedRow, 5).toString());
                }
            }
        });
        tblAttendance.setModel(new javax.swing.table.DefaultTableModel(
                new Object[][]{},
                new String[]{"ID", "Course", "Date", "Present"}
        ));
        loadAttendanceTable();
        loadCoursesIntoComboBox();
        tblAttendance.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                int selectedRow = tblAttendance.getSelectedRow();

                if (selectedRow != -1) {
                    selectedAttendanceId = Integer.parseInt(tblAttendance.getValueAt(selectedRow, 0).toString());

                    txtAttendanceCourse.setText(tblAttendance.getValueAt(selectedRow, 1).toString());
                    txtAttendanceDate.setText(tblAttendance.getValueAt(selectedRow, 2).toString());
                    cmbAttendancePresent.setSelectedItem(tblAttendance.getValueAt(selectedRow, 3).toString());
                    cmbAttendanceCourse.setSelectedItem(tblAttendance.getValueAt(selectedRow, 1).toString());
                }
            }
        });

    }

    private void loadCoursesTable() {
        dao.CourseDAO dao = new dao.CourseDAO();
        java.util.List<model.Course> courses = dao.getAllCourses();

        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblCourses.getModel();
        model.setRowCount(0);

        for (model.Course c : courses) {
            model.addRow(new Object[]{
                c.getId(),
                c.getName(),
                c.getType(),
                c.getDayOfWeek(),
                c.getStartTime(),
                c.getEndTime()
            });
        }
    }

    private void loadTasksTable() {
        dao.TaskDAO dao = new dao.TaskDAO();
        java.util.List<model.TaskItem> tasks = dao.getAllTasks();

        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblTasks.getModel();
        model.setRowCount(0);

        for (model.TaskItem t : tasks) {
            model.addRow(new Object[]{
                t.getId(),
                t.getTitle(),
                t.getCourseName(),
                t.getType(),
                t.getDeadline(),
                t.getStatus()
            });
        }
    }

    private void loadAttendanceTable() {
        dao.AttendanceDAO dao = new dao.AttendanceDAO();
        java.util.List<model.AttendanceRecord> records = dao.getAllAttendance();

        javax.swing.table.DefaultTableModel model = (javax.swing.table.DefaultTableModel) tblAttendance.getModel();
        model.setRowCount(0);

        for (model.AttendanceRecord r : records) {
            model.addRow(new Object[]{
                r.getId(),
                r.getCourseName(),
                r.getDate(),
                r.isPresent() ? "Present" : "Absent"
            });
        }
    }

    private void loadCoursesIntoComboBox() {
        dao.CourseDAO dao = new dao.CourseDAO();
        java.util.List<model.Course> courses = dao.getAllCourses();

        cmbAttendanceCourse.removeAllItems();

        for (model.Course c : courses) {
            cmbAttendanceCourse.addItem(c.getName());
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jTabbedPane1 = new javax.swing.JTabbedPane();
        jPanel1 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        txtCourseName = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        cmbType = new javax.swing.JComboBox<>();
        jLabel3 = new javax.swing.JLabel();
        cmbDay = new javax.swing.JComboBox<>();
        txtStartTime = new javax.swing.JTextField();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtEndTime = new javax.swing.JTextField();
        btnAddCourse = new javax.swing.JButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        tblCourses = new javax.swing.JTable();
        btnDeleteCourse = new javax.swing.JButton();
        btnUpdateCourse = new javax.swing.JButton();
        jPanel2 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        txtTaskTitle = new javax.swing.JTextField();
        jLabel7 = new javax.swing.JLabel();
        txtTaskCourse = new javax.swing.JTextField();
        jLabel8 = new javax.swing.JLabel();
        cmbTaskType = new javax.swing.JComboBox<>();
        jLabel9 = new javax.swing.JLabel();
        txtTaskDeadline = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        cmbTaskStatus = new javax.swing.JComboBox<>();
        btnAddTask = new javax.swing.JButton();
        scrollPane1 = new java.awt.ScrollPane();
        jScrollPane2 = new javax.swing.JScrollPane();
        tblTasks = new javax.swing.JTable();
        btnDeleteTask = new javax.swing.JButton();
        btnUpdateTask = new javax.swing.JButton();
        jPanel3 = new javax.swing.JPanel();
        jLabel11 = new javax.swing.JLabel();
        txtAttendanceCourse = new javax.swing.JTextField();
        jLabel12 = new javax.swing.JLabel();
        txtAttendanceDate = new javax.swing.JTextField();
        jLabel13 = new javax.swing.JLabel();
        cmbAttendancePresent = new javax.swing.JComboBox<>();
        btnAddAttendance = new javax.swing.JButton();
        jScrollPane3 = new javax.swing.JScrollPane();
        tblAttendance = new javax.swing.JTable();
        btnDeleteAttendance = new javax.swing.JButton();
        btnUpdateAttendance = new javax.swing.JButton();
        btnCalculateAttendance = new javax.swing.JButton();
        lblAttendancePercentageResult = new javax.swing.JLabel();
        cmbAttendanceCourse = new javax.swing.JComboBox<>();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jLabel1.setText(" Course Name");

        txtCourseName.setText("jTextField1");
        txtCourseName.addActionListener(this::txtCourseNameActionPerformed);

        jLabel2.setText("Type");

        cmbType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Course", "Lab", "Seminar" }));

        jLabel3.setText("Day");

        cmbDay.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Monday", "Tuesday", "Wednesday", "Thursday", "Friday" }));

        txtStartTime.setText("jTextField2");

        jLabel4.setText("Start Time");

        jLabel5.setText("End Time");

        txtEndTime.setText("jTextField3");

        btnAddCourse.setText("Add Course");
        btnAddCourse.addActionListener(this::btnAddCourseActionPerformed);

        jScrollPane1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jScrollPane1MouseClicked(evt);
            }
        });

        tblCourses.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "ID", "Name", "Type", "Day", "Start", "End"
            }
        ));
        tblCourses.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                tblCoursesMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(tblCourses);

        btnDeleteCourse.setText("Delete Course");
        btnDeleteCourse.addActionListener(this::btnDeleteCourseActionPerformed);

        btnUpdateCourse.setText("Edit Course");
        btnUpdateCourse.addActionListener(this::btnUpdateCourseActionPerformed);

        javax.swing.GroupLayout jPanel1Layout = new javax.swing.GroupLayout(jPanel1);
        jPanel1.setLayout(jPanel1Layout);
        jPanel1Layout.setHorizontalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 881, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel1Layout.createSequentialGroup()
                        .addComponent(jLabel1)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtCourseName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel2)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel3)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbDay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel4)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtStartTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel5)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtEndTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(btnAddCourse)
                        .addGap(18, 18, 18)
                        .addComponent(btnDeleteCourse)
                        .addGap(18, 18, 18)
                        .addComponent(btnUpdateCourse)))
                .addContainerGap(91, Short.MAX_VALUE))
        );
        jPanel1Layout.setVerticalGroup(
            jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel1, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtCourseName, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel2)
                    .addComponent(cmbType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel3)
                    .addComponent(cmbDay, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtStartTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel4)
                    .addComponent(jLabel5)
                    .addComponent(txtEndTime, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddCourse)
                    .addComponent(btnDeleteCourse)
                    .addComponent(btnUpdateCourse))
                .addGap(47, 47, 47)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 325, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(135, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Schedule", jPanel1);

        jLabel6.setText("Title");

        txtTaskTitle.setText("jTextField1");

        jLabel7.setText("Course");

        txtTaskCourse.setText("jTextField2");

        jLabel8.setText("Type");

        cmbTaskType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Homework", "Project", "Exam" }));

        jLabel9.setText("Deadline");

        txtTaskDeadline.setText("jTextField3");

        jLabel10.setText("Status");

        cmbTaskStatus.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Pending", "In Progress", "Done" }));

        btnAddTask.setText("Add Task");
        btnAddTask.addActionListener(this::btnAddTaskActionPerformed);

        tblTasks.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane2.setViewportView(tblTasks);

        scrollPane1.add(jScrollPane2);

        btnDeleteTask.setText("Delete Task");
        btnDeleteTask.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                btnDeleteTaskMouseClicked(evt);
            }
        });
        btnDeleteTask.addActionListener(this::btnDeleteTaskActionPerformed);

        btnUpdateTask.setText("Edit Task");
        btnUpdateTask.addActionListener(this::btnUpdateTaskActionPerformed);

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtTaskTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 45, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtTaskCourse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 47, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbTaskType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 51, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(txtTaskDeadline, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 52, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(cmbTaskStatus, javax.swing.GroupLayout.PREFERRED_SIZE, 80, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnAddTask)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnDeleteTask)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addComponent(btnUpdateTask))
                    .addComponent(scrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 929, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(137, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(14, 14, 14)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTaskTitle, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel7, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTaskCourse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel8, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbTaskType, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel9, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtTaskDeadline, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel10, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbTaskStatus, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddTask)
                    .addComponent(btnDeleteTask)
                    .addComponent(btnUpdateTask))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(scrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 451, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(38, Short.MAX_VALUE))
        );

        jTabbedPane1.addTab("Tasks", jPanel2);

        jLabel11.setText("Course");

        txtAttendanceCourse.setText("jTextField1");

        jLabel12.setText("Date");

        txtAttendanceDate.setText("jTextField2");

        jLabel13.setText("Present");

        cmbAttendancePresent.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Present", "Absent" }));

        btnAddAttendance.setText("Add Attendance");
        btnAddAttendance.addActionListener(this::btnAddAttendanceActionPerformed);

        tblAttendance.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        jScrollPane3.setViewportView(tblAttendance);

        btnDeleteAttendance.setText("Delete Attendance");
        btnDeleteAttendance.addActionListener(this::btnDeleteAttendanceActionPerformed);

        btnUpdateAttendance.setText("Edit Attendance");
        btnUpdateAttendance.addActionListener(this::btnUpdateAttendanceActionPerformed);

        btnCalculateAttendance.setText("Calculate %");
        btnCalculateAttendance.addActionListener(this::btnCalculateAttendanceActionPerformed);

        lblAttendancePercentageResult.setText("Attendance:");

        cmbAttendanceCourse.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Item 1", "Item 2", "Item 3", "Item 4" }));

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(11, 11, 11)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtAttendanceCourse, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(89, 89, 89))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addComponent(cmbAttendanceCourse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(btnCalculateAttendance)
                        .addGap(19, 19, 19)))
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(38, 38, 38)
                        .addComponent(lblAttendancePercentageResult, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel3Layout.createSequentialGroup()
                        .addGap(13, 13, 13)
                        .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(txtAttendanceDate, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(98, 98, 98)
                        .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 54, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addComponent(cmbAttendancePresent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(44, 44, 44)
                        .addComponent(btnAddAttendance)
                        .addGap(18, 18, 18)
                        .addComponent(btnDeleteAttendance)
                        .addGap(18, 18, 18)
                        .addComponent(btnUpdateAttendance)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 1002, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel11, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtAttendanceCourse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel12, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(txtAttendanceDate, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jLabel13, javax.swing.GroupLayout.PREFERRED_SIZE, 28, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(cmbAttendancePresent, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnAddAttendance)
                    .addComponent(btnDeleteAttendance)
                    .addComponent(btnUpdateAttendance))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnCalculateAttendance)
                    .addComponent(lblAttendancePercentageResult, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(cmbAttendanceCourse, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(43, 43, 43)
                .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, 421, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap())
        );

        jTabbedPane1.addTab("Attendance", jPanel3);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1)
                .addContainerGap())
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane1)
                .addGap(14, 14, 14))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtCourseNameActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtCourseNameActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtCourseNameActionPerformed

    private void btnAddCourseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddCourseActionPerformed
        String name = txtCourseName.getText();
        String type = cmbType.getSelectedItem().toString();
        String day = cmbDay.getSelectedItem().toString();
        String start = txtStartTime.getText();
        String end = txtEndTime.getText();
        
        if (name.isEmpty() || start.isEmpty() || end.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Completează toate câmpurile pentru curs.");
            return;
}
        model.Course course = new model.Course(name, type, day, start, end);

        dao.CourseDAO dao = new dao.CourseDAO();
        dao.addCourse(course);

        javax.swing.JOptionPane.showMessageDialog(this, "Curs adăugat cu succes.");
        loadCoursesTable();
        txtCourseName.setText("");
        txtStartTime.setText("");
        txtEndTime.setText("");// TODO add your handling code here:
    }//GEN-LAST:event_btnAddCourseActionPerformed

    private void btnDeleteCourseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteCourseActionPerformed
        int selectedRow = tblCourses.getSelectedRow();
    if (selectedRow == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Selectează un curs din tabel.");
        return;
    }

    int confirm = javax.swing.JOptionPane.showConfirmDialog(
     this,
        "Sigur vrei să ștergi cursul selectat?",
        "Confirmare ștergere",
        javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (confirm != javax.swing.JOptionPane.YES_OPTION) {
        return;
    }

    int id = Integer.parseInt(tblCourses.getValueAt(selectedRow, 0).toString());

    dao.CourseDAO dao = new dao.CourseDAO();
    dao.deleteCourse(id);

    loadCoursesTable();

    javax.swing.JOptionPane.showMessageDialog(this, "Curs șters cu succes.");
    }//GEN-LAST:event_btnDeleteCourseActionPerformed

    private void jScrollPane1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jScrollPane1MouseClicked

        // TODO add your handling code here:
    }//GEN-LAST:event_jScrollPane1MouseClicked

    private void btnUpdateCourseActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateCourseActionPerformed
        if (selectedCourseId == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecteaza un curs din tabel.");
            return;
        }

        String name = txtCourseName.getText();
        String type = cmbType.getSelectedItem().toString();
        String day = cmbDay.getSelectedItem().toString();
        String start = txtStartTime.getText();
        String end = txtEndTime.getText();
        
        if (name.isEmpty() || start.isEmpty() || end.isEmpty()) {
        javax.swing.JOptionPane.showMessageDialog(this, "Completează toate câmpurile pentru curs.");
        return;
            }
        model.Course course = new model.Course(name, type, day, start, end);
        course.setId(selectedCourseId);

        dao.CourseDAO dao = new dao.CourseDAO();
        dao.updateCourse(course);

        loadCoursesTable();

        javax.swing.JOptionPane.showMessageDialog(this, "Curs actualizat cu succes,");

        txtCourseName.setText("");
        txtStartTime.setText("");
        txtEndTime.setText("");
        selectedCourseId = -1;
        // TODO add your handling code here:
    }//GEN-LAST:event_btnUpdateCourseActionPerformed

    private void tblCoursesMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_tblCoursesMouseClicked
        int selectedRow = tblCourses.getSelectedRow();

        if (selectedRow != -1) {
            selectedCourseId = Integer.parseInt(tblCourses.getValueAt(selectedRow, 0).toString());

            txtCourseName.setText(tblCourses.getValueAt(selectedRow, 1).toString());
            cmbType.setSelectedItem(tblCourses.getValueAt(selectedRow, 2).toString());
            cmbDay.setSelectedItem(tblCourses.getValueAt(selectedRow, 3).toString());
            txtStartTime.setText(tblCourses.getValueAt(selectedRow, 4).toString());
            txtEndTime.setText(tblCourses.getValueAt(selectedRow, 5).toString());
        } // TODO add your handling code here:
    }//GEN-LAST:event_tblCoursesMouseClicked

    private void btnAddTaskActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddTaskActionPerformed
        String title = txtTaskTitle.getText();
        String course = txtTaskCourse.getText();
        String type = cmbTaskType.getSelectedItem().toString();
        String deadline = txtTaskDeadline.getText();
        String status = cmbTaskStatus.getSelectedItem().toString();
        
        if (title.isEmpty() || course.isEmpty() || deadline.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Completează toate câmpurile pentru task.");
            return;
        }
        model.TaskItem task = new model.TaskItem(title, course, type, deadline, status);

        dao.TaskDAO dao = new dao.TaskDAO();
        dao.addTask(task);

        loadTasksTable();

        javax.swing.JOptionPane.showMessageDialog(this, "Task adăugat cu succes.");

        txtTaskTitle.setText("");
        txtTaskCourse.setText("");
        txtTaskDeadline.setText("");
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddTaskActionPerformed

    private void btnDeleteTaskMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_btnDeleteTaskMouseClicked
        int selectedRow = tblTasks.getSelectedRow();

        if (selectedRow != -1) {
            selectedTaskId = Integer.parseInt(tblTasks.getValueAt(selectedRow, 0).toString());

            txtTaskTitle.setText(tblTasks.getValueAt(selectedRow, 1).toString());
            txtTaskCourse.setText(tblTasks.getValueAt(selectedRow, 2).toString());
            cmbTaskType.setSelectedItem(tblTasks.getValueAt(selectedRow, 3).toString());
            txtTaskDeadline.setText(tblTasks.getValueAt(selectedRow, 4).toString());
            cmbTaskStatus.setSelectedItem(tblTasks.getValueAt(selectedRow, 5).toString());
        }
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDeleteTaskMouseClicked

    private void btnDeleteTaskActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteTaskActionPerformed
        int selectedRow = tblTasks.getSelectedRow();

    if (selectedRow == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Selectează un task din tabel.");
        return;
    }

    int confirm = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Sigur vrei să ștergi task-ul selectat?",
        "Confirmare ștergere",
        javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (confirm != javax.swing.JOptionPane.YES_OPTION) {
        return;
    }

    int id = Integer.parseInt(tblTasks.getValueAt(selectedRow, 0).toString());

    dao.TaskDAO dao = new dao.TaskDAO();
    dao.deleteTask(id);

    loadTasksTable();

    javax.swing.JOptionPane.showMessageDialog(this, "Task șters cu succes.");
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDeleteTaskActionPerformed

    private void btnUpdateTaskActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateTaskActionPerformed
        if (selectedTaskId == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecteaza un task din tabel");
            return;
        }

        String title = txtTaskTitle.getText();
        String course = txtTaskCourse.getText();
        String type = cmbTaskType.getSelectedItem().toString();
        String deadline = txtTaskDeadline.getText();
        String status = cmbTaskStatus.getSelectedItem().toString();
        
        if (title.isEmpty() || course.isEmpty() || deadline.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Completează toate câmpurile pentru task.");
            return;
        }
        model.TaskItem task = new model.TaskItem(title, course, type, deadline, status);
        task.setId(selectedTaskId);

        dao.TaskDAO dao = new dao.TaskDAO();
        dao.updateTask(task);

        loadTasksTable();

        javax.swing.JOptionPane.showMessageDialog(this, "Task actualizat cu succes. ");

        txtTaskTitle.setText("");
        txtTaskCourse.setText("");
        txtTaskDeadline.setText("");
        selectedTaskId = -1;
        // TODO add your handling code here:
    }//GEN-LAST:event_btnUpdateTaskActionPerformed

    private void btnAddAttendanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddAttendanceActionPerformed
        String course = txtAttendanceCourse.getText();
        String date = txtAttendanceDate.getText();
        boolean present = cmbAttendancePresent.getSelectedItem().toString().equals("Present");
        
        if (course.isEmpty() || date.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Completează toate câmpurile pentru prezență.");
            return;
        }
        model.AttendanceRecord record = new model.AttendanceRecord(course, date, present);

        dao.AttendanceDAO dao = new dao.AttendanceDAO();
        dao.addAttendance(record);

        loadAttendanceTable();

        javax.swing.JOptionPane.showMessageDialog(this, "Prezenta a fost adaugata cu succes!");

        txtAttendanceCourse.setText("");
        txtAttendanceDate.setText("");
        // TODO add your handling code here:
    }//GEN-LAST:event_btnAddAttendanceActionPerformed

    private void btnDeleteAttendanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnDeleteAttendanceActionPerformed
        int selectedRow = tblAttendance.getSelectedRow();

    if (selectedRow == -1) {
        javax.swing.JOptionPane.showMessageDialog(this, "Selectează o înregistrare din tabel.");
        return;
    }

    int confirm = javax.swing.JOptionPane.showConfirmDialog(
        this,
        "Sigur vrei să ștergi înregistrarea selectată?",
        "Confirmare ștergere",
        javax.swing.JOptionPane.YES_NO_OPTION
    );

    if (confirm != javax.swing.JOptionPane.YES_OPTION) {
        return;
    }

    int id = Integer.parseInt(tblAttendance.getValueAt(selectedRow, 0).toString());

    dao.AttendanceDAO dao = new dao.AttendanceDAO();
    dao.deleteAttendance(id);

    loadAttendanceTable();

    javax.swing.JOptionPane.showMessageDialog(this, "Attendance șters cu succes.");
        // TODO add your handling code here:
    }//GEN-LAST:event_btnDeleteAttendanceActionPerformed

    private void btnUpdateAttendanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnUpdateAttendanceActionPerformed
        if (selectedAttendanceId == -1) {
            javax.swing.JOptionPane.showMessageDialog(this, "Selecteaza o inregistrare din tabel.");
            return;
        }

        String course = txtAttendanceCourse.getText();
        String date = txtAttendanceDate.getText();
        boolean present = cmbAttendancePresent.getSelectedItem().toString().equals("Present");
        
        if (course.isEmpty() || date.isEmpty()) {
            javax.swing.JOptionPane.showMessageDialog(this, "Completează toate câmpurile pentru prezență.");
            return;
        }
        model.AttendanceRecord record = new model.AttendanceRecord(course, date, present);
        record.setId(selectedAttendanceId);

        dao.AttendanceDAO dao = new dao.AttendanceDAO();
        dao.updateAttendance(record);

        loadAttendanceTable();

        javax.swing.JOptionPane.showMessageDialog(this, "Attendance actualizat cu succes!");

        txtAttendanceCourse.setText("");
        txtAttendanceDate.setText("");
        selectedAttendanceId = -1;
        // TODO add your handling code here:
    }//GEN-LAST:event_btnUpdateAttendanceActionPerformed

    private void btnCalculateAttendanceActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCalculateAttendanceActionPerformed
    String courseName = cmbAttendanceCourse.getSelectedItem().toString();

    dao.AttendanceDAO dao = new dao.AttendanceDAO();
    double percentage = dao.getAttendancePercentage(courseName);

    lblAttendancePercentageResult.setText(String.format("Attendance: %.2f%%", percentage));
        // TODO add your handling code here:
    }//GEN-LAST:event_btnCalculateAttendanceActionPerformed

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new MainFrame().setVisible(true));
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddAttendance;
    private javax.swing.JButton btnAddCourse;
    private javax.swing.JButton btnAddTask;
    private javax.swing.JButton btnCalculateAttendance;
    private javax.swing.JButton btnDeleteAttendance;
    private javax.swing.JButton btnDeleteCourse;
    private javax.swing.JButton btnDeleteTask;
    private javax.swing.JButton btnUpdateAttendance;
    private javax.swing.JButton btnUpdateCourse;
    private javax.swing.JButton btnUpdateTask;
    private javax.swing.JComboBox<String> cmbAttendanceCourse;
    private javax.swing.JComboBox<String> cmbAttendancePresent;
    private javax.swing.JComboBox<String> cmbDay;
    private javax.swing.JComboBox<String> cmbTaskStatus;
    private javax.swing.JComboBox<String> cmbTaskType;
    private javax.swing.JComboBox<String> cmbType;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel13;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel7;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JTabbedPane jTabbedPane1;
    private javax.swing.JLabel lblAttendancePercentageResult;
    private java.awt.ScrollPane scrollPane1;
    private javax.swing.JTable tblAttendance;
    private javax.swing.JTable tblCourses;
    private javax.swing.JTable tblTasks;
    private javax.swing.JTextField txtAttendanceCourse;
    private javax.swing.JTextField txtAttendanceDate;
    private javax.swing.JTextField txtCourseName;
    private javax.swing.JTextField txtEndTime;
    private javax.swing.JTextField txtStartTime;
    private javax.swing.JTextField txtTaskCourse;
    private javax.swing.JTextField txtTaskDeadline;
    private javax.swing.JTextField txtTaskTitle;
    // End of variables declaration//GEN-END:variables
}
