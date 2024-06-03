/*==============================================================*/
/* DBMS name:      MySQL 5.0                                    */
/* Created on:     2024/6/3 14:52:03                            */
/*==============================================================*/


drop table if exists DOWNLOAD;

drop table if exists 信息;

drop table if exists 学生;

drop table if exists 教师;

drop table if exists 文件;

drop table if exists 管理员;

drop table if exists 课程;

/*==============================================================*/
/* Table: DOWNLOAD                                              */
/*==============================================================*/
create table DOWNLOAD
(
   StudentID            int not null,
   FileID               int not null,
   primary key (StudentID, FileID)
);

/*==============================================================*/
/* Table: 信息                                                    */
/*==============================================================*/
create table 信息
(
   MessageID            int not null,
   TeacherID            int,
   Content              text,
   PublishDate          date,
   Fk1TeacherID         int,
   primary key (MessageID)
);

/*==============================================================*/
/* Table: 学生                                                    */
/*==============================================================*/
create table 学生
(
   StudentID            int not null,
   SName                char(256),
   SEmail               char(256),
   SPassword            char(256),
   primary key (StudentID)
);

/*==============================================================*/
/* Table: 教师                                                    */
/*==============================================================*/
create table 教师
(
   TeacherID            int not null,
   TName                char(256),
   TPassword            char(256),
   TEmail               char(256),
   primary key (TeacherID)
);

/*==============================================================*/
/* Table: 文件                                                    */
/*==============================================================*/
create table 文件
(
   FileID               int not null,
   CourseID             int,
   FileName             char(256),
   FilePath             char(256),
   FkCourseID           int,
   primary key (FileID)
);

/*==============================================================*/
/* Table: 管理员                                                   */
/*==============================================================*/
create table 管理员
(
   AdminID              int not null,
   AName                char(256),
   APassword            char(256),
   AEmail               char(256),
   primary key (AdminID)
);

/*==============================================================*/
/* Table: 课程                                                    */
/*==============================================================*/
create table 课程
(
   CourseID             int not null,
   TeacherID            int,
   CourseName           char(256),
   CourseDsecription    char(256),
   FkTeacherID          int,
   primary key (CourseID)
);

alter table DOWNLOAD add constraint FK_DOWNLOAD foreign key (StudentID)
      references 学生 (StudentID) on delete restrict on update restrict;

alter table DOWNLOAD add constraint FK_DOWNLOAD2 foreign key (FileID)
      references 文件 (FileID) on delete restrict on update restrict;

alter table 信息 add constraint FK_PUBLISH foreign key (TeacherID)
      references 教师 (TeacherID) on delete restrict on update restrict;

alter table 文件 add constraint FK_CONTAIN foreign key (CourseID)
      references 课程 (CourseID) on delete restrict on update restrict;

alter table 课程 add constraint FK_TEACH foreign key (TeacherID)
      references 教师 (TeacherID) on delete restrict on update restrict;

