/*
 Navicat Premium Data Transfer

 Source Server         : lm
 Source Server Type    : MySQL
 Source Server Version : 50734
 Source Host           : 81.71.46.41:3306
 Source Schema         : video-chain

 Target Server Type    : MySQL
 Target Server Version : 50734
 File Encoding         : 65001

 Date: 05/04/2023 04:58:03
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for oauth_client_details
-- ----------------------------
DROP TABLE IF EXISTS `oauth_client_details`;
CREATE TABLE `oauth_client_details`  (
  `client_id` varchar(256) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL,
  `resource_ids` varchar(256) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `client_secret` varchar(256) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `scope` varchar(256) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `authorized_grant_types` varchar(256) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `web_server_redirect_uri` varchar(256) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `authorities` varchar(256) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `access_token_validity` int(11) NULL DEFAULT NULL,
  `refresh_token_validity` int(11) NULL DEFAULT NULL,
  `additional_information` varchar(4096) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `autoapprove` varchar(256) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`client_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of oauth_client_details
-- ----------------------------
INSERT INTO `oauth_client_details` VALUES ('client', NULL, '123456', 'all', 'password,refresh_token', NULL, NULL, 36000, 72000, NULL, 'true');
INSERT INTO `oauth_client_details` VALUES ('xmu-chain-admin', NULL, '123456', 'all', 'password,refresh_token,captcha,exchange', NULL, NULL, 36000, 72000, NULL, 'true');
INSERT INTO `oauth_client_details` VALUES ('xmu-chain-app', NULL, '123456', 'all', 'password,refresh_token,captcha,wechat', NULL, NULL, 36000, 72000, NULL, 'true');

-- ----------------------------
-- Table structure for sys_company
-- ----------------------------
DROP TABLE IF EXISTS `sys_company`;
CREATE TABLE `sys_company`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `admin_id` bigint(20) NULL DEFAULT NULL COMMENT '企业管理员（仅用于超管进入后台使用）',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'user' COMMENT '企业名称',
  `uscc` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '统一社会信用代码',
  `legal_person` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '法人姓名',
  `legal_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '法人身份证号',
  `contact_info` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系方式',
  `business_license` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '营业执照',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `deleted` int(1) NULL DEFAULT 0 COMMENT '逻辑删除：0未删除、1已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_company
-- ----------------------------
INSERT INTO `sys_company` VALUES (1, 1, '世安', '123456789111111111111111111111111111111111111111111', '李明', '123456789', '广东省广州市番禺区暨南大学，李明，123456789', 'QmZBfJbhAvUXkQbTTRn7WdniKy1WQoHzk6qdg3uqzngVD9', '2023-01-08 17:43:08', '2023-03-24 11:26:51', 0);
INSERT INTO `sys_company` VALUES (2, 3, '广州核心科技股份有限公司', '1234567890', '李彤', '1234567890', '广东省广州市番禺区新造镇曾边村', 'QmXJPdmQkoHFieei3VBpaFjtM1iKsXevuh95nzx6vASgqC', '2023-02-16 17:25:11', '2023-02-16 17:27:31', 0);
INSERT INTO `sys_company` VALUES (3, 5, '中国统一有限公司', '11213141', '王统一', '123321456654', '湖南省郴州市北湖区', 'QmeePbb5bJ3QHvyqiXu7JkjV8FUBKptrwg4XQmJkuXsb5f', '2023-03-11 10:05:35', '2023-03-17 10:15:52', 0);
INSERT INTO `sys_company` VALUES (4, 6, '123123', '123123123', '李通123', '123456789', '15625110439', 'QmUqQWS6xM2JvaJyxmxuV5uNbqWfqkLU6UjrwezGpNtLiK', '2023-03-16 10:12:25', '2023-03-16 10:12:26', 0);

-- ----------------------------
-- Table structure for sys_log
-- ----------------------------
DROP TABLE IF EXISTS `sys_log`;
CREATE TABLE `sys_log`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '日志ID',
  `ip` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'IP',
  `uri` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'URI',
  `method` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '请求类型',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '操作企业ID',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '操作用户ID',
  `username` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '操作用户名',
  `request_param` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '请求参数',
  `request_body` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '请求体',
  `response_data` longtext CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '响应体',
  `request_time` datetime(0) NULL DEFAULT NULL COMMENT '请求时间',
  `response_time` datetime(0) NULL DEFAULT NULL COMMENT '响应时间',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5535 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_menu`;
CREATE TABLE `sys_menu`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `pid` bigint(20) NULL DEFAULT 0 COMMENT '父节点ID',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '名字',
  `path` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '路由路径',
  `component` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '组件路径',
  `redirect` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '重定向路径',
  `icon` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图标',
  `sort` int(11) NULL DEFAULT 0 COMMENT '排序',
  `hidden` bit(1) NULL DEFAULT NULL COMMENT '是否隐藏',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 608 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_menu
-- ----------------------------
INSERT INTO `sys_menu` VALUES (1, 0, '基本管理', '/me', 'Layout', NULL, 'el-icon-house', 1, NULL, '2023-01-08 17:43:08', '2023-03-25 22:09:58');
INSERT INTO `sys_menu` VALUES (2, 0, '超管管理', '/admin', 'Layout', NULL, 'el-icon-setting', 2, NULL, '2023-03-19 14:43:05', '2023-03-19 16:15:39');
INSERT INTO `sys_menu` VALUES (3, 0, '模板管理', '/template', 'Layout', NULL, 'el-icon-files', 3, NULL, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_menu` VALUES (4, 0, '视频管理', '/video', 'Layout', NULL, 'el-icon-collection', 4, NULL, '2023-01-08 17:43:08', '2023-01-15 16:05:42');
INSERT INTO `sys_menu` VALUES (5, 0, '标签管理', '/tag', 'Layout', NULL, 'el-icon-paperclip', 5, NULL, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_menu` VALUES (6, 0, '扫码管理', '/scan', 'Layout', NULL, 'el-icon-full-screen', 6, NULL, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_menu` VALUES (101, 1, '企业信息', 'company', 'me/company', NULL, 'el-icon-office-building', 1, NULL, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_menu` VALUES (102, 1, '用户管理', 'user', 'me/user', NULL, 'el-icon-user', 2, NULL, '2023-01-08 17:43:08', '2023-03-19 15:13:33');
INSERT INTO `sys_menu` VALUES (103, 1, '修改信息', 'info', 'me/info', NULL, 'el-icon-edit', 3, NULL, '2023-01-08 17:43:08', '2023-03-19 15:13:29');
INSERT INTO `sys_menu` VALUES (104, 1, '修改密码', 'password', 'me/password', NULL, 'el-icon-edit-outline', 4, NULL, '2023-01-08 17:43:08', '2023-03-19 15:13:25');
INSERT INTO `sys_menu` VALUES (201, 2, '企业管理', 'company', 'admin/company', NULL, 'el-icon-office-building', 1, NULL, '2023-01-08 17:43:08', '2023-03-19 15:13:05');
INSERT INTO `sys_menu` VALUES (202, 2, '用户管理', 'user', 'admin/user', NULL, 'el-icon-user', 2, NULL, '2023-03-19 14:44:38', '2023-03-19 15:13:47');
INSERT INTO `sys_menu` VALUES (203, 2, '角色管理', 'role', 'admin/role', NULL, 'el-icon-bell', 3, NULL, '2023-01-08 17:43:08', '2023-03-19 15:13:11');
INSERT INTO `sys_menu` VALUES (204, 2, '菜单管理', 'menu', 'admin/menu', NULL, 'el-icon-menu', 4, NULL, '2023-01-08 17:43:08', '2023-03-19 15:13:13');
INSERT INTO `sys_menu` VALUES (205, 2, '权限管理', 'permission', 'admin/permission', NULL, 'el-icon-s-grid', 5, NULL, '2023-01-08 17:43:08', '2023-03-19 15:13:20');
INSERT INTO `sys_menu` VALUES (206, 2, '日志管理', 'log', 'admin/log', '', 'el-icon-tickets', 6, NULL, '2023-03-19 14:48:11', '2023-03-19 15:13:57');
INSERT INTO `sys_menu` VALUES (301, 3, '属性模板', 'prop', 'template/prop', NULL, 'el-icon-s-check', 1, NULL, '2023-01-08 17:43:08', '2023-01-15 15:35:06');
INSERT INTO `sys_menu` VALUES (302, 3, '环节模板', 'phase', 'template/phase', NULL, 'el-icon-magic-stick', 2, NULL, '2023-01-08 17:43:08', '2023-03-19 15:14:24');
INSERT INTO `sys_menu` VALUES (401, 4, '视频管理', 'index', 'video/index', NULL, 'el-icon-collection', 1, NULL, '2023-01-08 17:43:08', '2023-01-15 16:05:50');
INSERT INTO `sys_menu` VALUES (402, 4, '视频属性', 'prop', 'video/prop', NULL, NULL, 10, b'1', '2023-01-08 17:43:08', '2023-01-15 16:06:17');
INSERT INTO `sys_menu` VALUES (403, 4, '视频环节', 'phase', 'video/phase', NULL, NULL, 11, b'1', '2023-01-08 17:43:08', '2023-01-15 16:06:11');
INSERT INTO `sys_menu` VALUES (501, 5, '标签码包', 'pack', 'tag/pack', NULL, 'el-icon-notebook-1', 1, NULL, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_menu` VALUES (502, 5, '标签记录', 'record', 'tag/record', NULL, 'el-icon-notebook-2', 2, NULL, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_menu` VALUES (601, 6, '扫码记录', 'record', 'scan/record', NULL, 'el-icon-date', 1, NULL, '2023-01-08 17:43:08', '2023-03-19 21:23:39');
INSERT INTO `sys_menu` VALUES (602, 6, '扫码统计', 'stat', 'scan/stat', NULL, 'el-icon-place', 2, NULL, '2023-01-08 17:43:08', '2023-01-08 17:43:08');

-- ----------------------------
-- Table structure for sys_permission
-- ----------------------------
DROP TABLE IF EXISTS `sys_permission`;
CREATE TABLE `sys_permission`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `pid` bigint(20) NULL DEFAULT 0 COMMENT '父节点ID',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '名字',
  `url` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '接口路径',
  `method` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '接口方法（*、GET、POST、PUT、DELETE等）',
  `btn_perm` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '按钮权限',
  `icon` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '图标',
  `sort` int(11) NULL DEFAULT 0 COMMENT '排序',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1014 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_permission
-- ----------------------------
INSERT INTO `sys_permission` VALUES (1, 0, '个人管理', '/**/me/**', '*', 'ME', NULL, 1, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_permission` VALUES (2, 0, '企业管理', '/**/company/**', '*', 'COMPANY', NULL, 2, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_permission` VALUES (3, 0, '用户管理', '/**/user/**', '*', 'USER', NULL, 3, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_permission` VALUES (4, 0, '角色管理', '/**/role/**', '*', 'ROLE', NULL, 4, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_permission` VALUES (5, 0, '菜单管理', '/**/menu/**', '*', 'MENU', NULL, 5, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_permission` VALUES (6, 0, '权限管理', '/**/permission/**', '*', 'PERMISSION', NULL, 6, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_permission` VALUES (7, 0, '模板管理', '/**/template/**', '*', 'TEMPLATE', NULL, 7, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_permission` VALUES (8, 0, '视频管理', '/**/video/**', '*', 'VIDEO', NULL, 8, '2023-01-08 17:43:08', '2023-01-15 16:49:19');
INSERT INTO `sys_permission` VALUES (9, 0, '视频管理：属性', '/**/video/prop/**', '*', 'VIDEO_PROP', NULL, 9, '2023-01-08 17:43:08', '2023-01-15 16:51:37');
INSERT INTO `sys_permission` VALUES (10, 0, '视频管理：环节', '/**/video/phase/**', '*', 'VIDEO_PHASE', NULL, 10, '2023-01-08 17:43:08', '2023-01-15 16:49:40');
INSERT INTO `sys_permission` VALUES (11, 0, '标签管理', '/**/tag/**', '*', 'TAG', NULL, 11, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_permission` VALUES (12, 0, '扫码管理', '/**/scan/**', '*', 'SCAN', NULL, 12, '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_permission` VALUES (801, 8, '查询视频', '/**/video/*', 'GET', 'VIEW_VIDEO', NULL, 1, '2023-01-08 17:43:08', '2023-01-15 16:51:32');
INSERT INTO `sys_permission` VALUES (802, 8, '添加视频', '/**/video', 'POST', 'ADD_VIDEO', NULL, 2, '2023-01-08 17:43:08', '2023-01-15 16:51:29');
INSERT INTO `sys_permission` VALUES (803, 8, '删除视频', '/**/video/*', 'DELETE', 'DELETE_VIDEO', NULL, 3, '2023-01-08 17:43:08', '2023-01-15 16:51:26');
INSERT INTO `sys_permission` VALUES (806, 8, '修改视频状态', '/**/video/status', 'POST', 'EDIT_VIDEO_STATUS', NULL, 6, '2023-01-08 17:43:08', '2023-01-15 16:51:23');
INSERT INTO `sys_permission` VALUES (901, 9, '查询属性', '/**/prop/*', 'GET', 'VIEW_PROP', NULL, 1, '2023-01-08 17:43:08', '2023-01-15 16:51:18');
INSERT INTO `sys_permission` VALUES (902, 9, '修改属性', '/**/prop/*', 'PUT', 'EDIT_PROP', NULL, 2, '2023-01-08 17:43:08', '2023-01-15 16:51:15');
INSERT INTO `sys_permission` VALUES (903, 9, '上链属性', '/**/prop/chain/*', 'POST', 'CHAIN_PROP', NULL, 3, '2023-01-08 17:43:08', '2023-01-15 16:51:11');
INSERT INTO `sys_permission` VALUES (1001, 10, '查询环节', '/**/phase/*', 'GET', 'VIEW_PHASE', NULL, 1, '2023-01-08 17:43:08', '2023-01-15 16:50:56');
INSERT INTO `sys_permission` VALUES (1002, 10, '添加环节', '/**/phase', 'POST', 'ADD_PHASE', NULL, 2, '2023-01-08 17:43:08', '2023-01-15 16:50:58');
INSERT INTO `sys_permission` VALUES (1003, 10, '修改环节', '/**/phase/*', 'PUT', 'EDIT_PHASE', NULL, 3, '2023-01-08 17:43:08', '2023-01-15 16:51:01');
INSERT INTO `sys_permission` VALUES (1004, 10, '删除环节', '/**/phase/*', 'DELETE', 'DELETE_PHASE', NULL, 4, '2023-01-08 17:43:08', '2023-01-15 16:51:04');
INSERT INTO `sys_permission` VALUES (1005, 10, '上链环节', '/**/phase/chain/*', 'POST', 'CHAIN_PHASE', NULL, 5, '2023-01-08 17:43:08', '2023-01-15 16:51:08');

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '名字',
  `value` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '标签',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '超级管理员', 'SUPER_ADMIN', '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_role` VALUES (2, '企业管理员', 'COMPANY_ADMIN', '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_role` VALUES (3, '企业员工', 'COMPANY_MEMBER', '2023-01-08 17:43:08', '2023-01-08 17:43:08');
INSERT INTO `sys_role` VALUES (4, '测试角色', 'TEST_MEMBER', '2023-03-24 14:15:07', '2023-03-26 10:15:25');

-- ----------------------------
-- Table structure for sys_role_menu
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_menu`;
CREATE TABLE `sys_role_menu`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `menu_id` bigint(20) NOT NULL COMMENT '菜单ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 62 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_menu
-- ----------------------------
INSERT INTO `sys_role_menu` VALUES (1, 1, 1);
INSERT INTO `sys_role_menu` VALUES (2, 1, 101);
INSERT INTO `sys_role_menu` VALUES (3, 1, 102);
INSERT INTO `sys_role_menu` VALUES (4, 1, 103);
INSERT INTO `sys_role_menu` VALUES (5, 1, 104);
INSERT INTO `sys_role_menu` VALUES (6, 1, 2);
INSERT INTO `sys_role_menu` VALUES (7, 1, 201);
INSERT INTO `sys_role_menu` VALUES (8, 1, 202);
INSERT INTO `sys_role_menu` VALUES (9, 1, 203);
INSERT INTO `sys_role_menu` VALUES (10, 1, 204);
INSERT INTO `sys_role_menu` VALUES (11, 1, 205);
INSERT INTO `sys_role_menu` VALUES (12, 1, 206);
INSERT INTO `sys_role_menu` VALUES (13, 1, 3);
INSERT INTO `sys_role_menu` VALUES (14, 1, 301);
INSERT INTO `sys_role_menu` VALUES (15, 1, 302);
INSERT INTO `sys_role_menu` VALUES (16, 1, 4);
INSERT INTO `sys_role_menu` VALUES (17, 1, 401);
INSERT INTO `sys_role_menu` VALUES (18, 1, 402);
INSERT INTO `sys_role_menu` VALUES (19, 1, 403);
INSERT INTO `sys_role_menu` VALUES (20, 1, 5);
INSERT INTO `sys_role_menu` VALUES (21, 1, 501);
INSERT INTO `sys_role_menu` VALUES (22, 1, 502);
INSERT INTO `sys_role_menu` VALUES (23, 1, 6);
INSERT INTO `sys_role_menu` VALUES (24, 1, 601);
INSERT INTO `sys_role_menu` VALUES (25, 1, 602);
INSERT INTO `sys_role_menu` VALUES (26, 2, 1);
INSERT INTO `sys_role_menu` VALUES (27, 2, 101);
INSERT INTO `sys_role_menu` VALUES (28, 2, 102);
INSERT INTO `sys_role_menu` VALUES (29, 2, 103);
INSERT INTO `sys_role_menu` VALUES (30, 2, 104);
INSERT INTO `sys_role_menu` VALUES (31, 2, 3);
INSERT INTO `sys_role_menu` VALUES (32, 2, 301);
INSERT INTO `sys_role_menu` VALUES (33, 2, 302);
INSERT INTO `sys_role_menu` VALUES (34, 2, 4);
INSERT INTO `sys_role_menu` VALUES (35, 2, 401);
INSERT INTO `sys_role_menu` VALUES (36, 2, 402);
INSERT INTO `sys_role_menu` VALUES (37, 2, 403);
INSERT INTO `sys_role_menu` VALUES (38, 2, 5);
INSERT INTO `sys_role_menu` VALUES (39, 2, 501);
INSERT INTO `sys_role_menu` VALUES (40, 2, 502);
INSERT INTO `sys_role_menu` VALUES (41, 2, 6);
INSERT INTO `sys_role_menu` VALUES (42, 2, 601);
INSERT INTO `sys_role_menu` VALUES (43, 2, 602);
INSERT INTO `sys_role_menu` VALUES (44, 3, 1);
INSERT INTO `sys_role_menu` VALUES (45, 3, 103);
INSERT INTO `sys_role_menu` VALUES (46, 3, 104);
INSERT INTO `sys_role_menu` VALUES (47, 3, 3);
INSERT INTO `sys_role_menu` VALUES (48, 3, 301);
INSERT INTO `sys_role_menu` VALUES (49, 3, 302);
INSERT INTO `sys_role_menu` VALUES (50, 3, 4);
INSERT INTO `sys_role_menu` VALUES (51, 3, 401);
INSERT INTO `sys_role_menu` VALUES (52, 3, 402);
INSERT INTO `sys_role_menu` VALUES (53, 3, 403);

-- ----------------------------
-- Table structure for sys_role_permission
-- ----------------------------
DROP TABLE IF EXISTS `sys_role_permission`;
CREATE TABLE `sys_role_permission`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  `permission_id` bigint(20) NOT NULL COMMENT '权限ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 68 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role_permission
-- ----------------------------
INSERT INTO `sys_role_permission` VALUES (1, 1, 1);
INSERT INTO `sys_role_permission` VALUES (2, 1, 2);
INSERT INTO `sys_role_permission` VALUES (3, 1, 3);
INSERT INTO `sys_role_permission` VALUES (4, 1, 4);
INSERT INTO `sys_role_permission` VALUES (5, 1, 5);
INSERT INTO `sys_role_permission` VALUES (6, 1, 6);
INSERT INTO `sys_role_permission` VALUES (7, 1, 7);
INSERT INTO `sys_role_permission` VALUES (8, 1, 8);
INSERT INTO `sys_role_permission` VALUES (9, 1, 801);
INSERT INTO `sys_role_permission` VALUES (10, 1, 802);
INSERT INTO `sys_role_permission` VALUES (11, 1, 803);
INSERT INTO `sys_role_permission` VALUES (12, 1, 806);
INSERT INTO `sys_role_permission` VALUES (13, 1, 9);
INSERT INTO `sys_role_permission` VALUES (14, 1, 901);
INSERT INTO `sys_role_permission` VALUES (15, 1, 902);
INSERT INTO `sys_role_permission` VALUES (16, 1, 903);
INSERT INTO `sys_role_permission` VALUES (17, 1, 10);
INSERT INTO `sys_role_permission` VALUES (18, 1, 1001);
INSERT INTO `sys_role_permission` VALUES (19, 1, 1002);
INSERT INTO `sys_role_permission` VALUES (20, 1, 1003);
INSERT INTO `sys_role_permission` VALUES (21, 1, 1004);
INSERT INTO `sys_role_permission` VALUES (22, 1, 1005);
INSERT INTO `sys_role_permission` VALUES (23, 1, 11);
INSERT INTO `sys_role_permission` VALUES (24, 1, 12);
INSERT INTO `sys_role_permission` VALUES (25, 2, 1);
INSERT INTO `sys_role_permission` VALUES (26, 2, 3);
INSERT INTO `sys_role_permission` VALUES (27, 2, 7);
INSERT INTO `sys_role_permission` VALUES (28, 2, 8);
INSERT INTO `sys_role_permission` VALUES (29, 2, 801);
INSERT INTO `sys_role_permission` VALUES (30, 2, 802);
INSERT INTO `sys_role_permission` VALUES (31, 2, 803);
INSERT INTO `sys_role_permission` VALUES (32, 2, 806);
INSERT INTO `sys_role_permission` VALUES (33, 2, 9);
INSERT INTO `sys_role_permission` VALUES (34, 2, 901);
INSERT INTO `sys_role_permission` VALUES (35, 2, 902);
INSERT INTO `sys_role_permission` VALUES (36, 2, 903);
INSERT INTO `sys_role_permission` VALUES (37, 2, 10);
INSERT INTO `sys_role_permission` VALUES (38, 2, 1001);
INSERT INTO `sys_role_permission` VALUES (39, 2, 1002);
INSERT INTO `sys_role_permission` VALUES (40, 2, 1003);
INSERT INTO `sys_role_permission` VALUES (41, 2, 1004);
INSERT INTO `sys_role_permission` VALUES (42, 2, 1005);
INSERT INTO `sys_role_permission` VALUES (43, 2, 11);
INSERT INTO `sys_role_permission` VALUES (44, 2, 12);
INSERT INTO `sys_role_permission` VALUES (45, 3, 1);
INSERT INTO `sys_role_permission` VALUES (46, 3, 7);
INSERT INTO `sys_role_permission` VALUES (47, 3, 8);
INSERT INTO `sys_role_permission` VALUES (48, 3, 801);
INSERT INTO `sys_role_permission` VALUES (49, 3, 802);
INSERT INTO `sys_role_permission` VALUES (50, 3, 803);
INSERT INTO `sys_role_permission` VALUES (51, 3, 806);
INSERT INTO `sys_role_permission` VALUES (52, 3, 9);
INSERT INTO `sys_role_permission` VALUES (53, 3, 901);
INSERT INTO `sys_role_permission` VALUES (54, 3, 902);
INSERT INTO `sys_role_permission` VALUES (55, 3, 10);
INSERT INTO `sys_role_permission` VALUES (56, 3, 1001);
INSERT INTO `sys_role_permission` VALUES (57, 3, 1002);
INSERT INTO `sys_role_permission` VALUES (58, 3, 1003);
INSERT INTO `sys_role_permission` VALUES (59, 3, 1004);
INSERT INTO `sys_role_permission` VALUES (60, 3, 1005);
INSERT INTO `sys_role_permission` VALUES (61, 3, 12);
INSERT INTO `sys_role_permission` VALUES (62, 4, 1);
INSERT INTO `sys_role_permission` VALUES (63, 2, 2);
INSERT INTO `sys_role_permission` VALUES (67, 2, 4);

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '企业ID',
  `username` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '账号',
  `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '密码',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '姓名',
  `phone` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '手机',
  `email` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '邮箱',
  `avatar` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy' COMMENT '头像',
  `birthday` date NULL DEFAULT NULL COMMENT '生日',
  `gender` tinyint(4) NULL DEFAULT NULL COMMENT '性别：0未知、1男性、2女性',
  `enabled` bit(1) NULL DEFAULT b'1' COMMENT '是否可用',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `deleted` int(1) NULL DEFAULT 0 COMMENT '逻辑删除：0未删除、1已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 1, 'admin', '$2a$10$Psi6iVtcwUL5XLpPTV.Jn.Mw1k8y2Quj2egSNrgz0iYm0YECOpORy', '张经理', '15521106350', '1656704949@qq.com', 'QmYTMerJcBZxgkvKrzRw2iLcPJkDLVGUEkvi3odMkZLLiA', '1997-11-27', 0, b'1', '2023-01-08 17:43:08', '2023-03-21 17:35:33', 0);
INSERT INTO `sys_user` VALUES (2, 1, 'wcd', '$2a$10$dVg17Em4oPC3prjX4qvtj.JIJ9XNBcInbP6PFSQNb8yFWAPPyWKJm', '温才东', '18565214138', '12345678@qq.com', 'QmUKyM6V9AiShJwYzi4VjasdMLscMUwjxAA8bBABywDbiJ', NULL, 1, b'1', '2023-02-14 10:21:47', '2023-02-14 10:23:18', 0);
INSERT INTO `sys_user` VALUES (3, 2, 'litong', '$2a$10$d46IWFmAmZ5rPNIDG3eVm.grV6Fjn9MALIKq/PKy5Kv0Hyaj2rjy.', '李彤一', '15625110439', '577729618@qq.com', 'QmYTMerJcBZxgkvKrzRw2iLcPJkDLVGUEkvi3odMkZLLiA', NULL, NULL, b'1', '2023-02-16 17:25:12', '2023-03-24 11:17:08', 0);
INSERT INTO `sys_user` VALUES (4, 1, 'gnotil', '$2a$10$bGa/7Quig5dKrqxH5oSUMOeNTbqjx5PfsRvIcdPsDBjdxDMCk0fkS', '李彤一', '15625110439', '577729618@qq.com', 'QmUjCdxeKuVH4PUyDhR34uzjVH1JRTusGazFXMSvX4KakB', '1997-09-21', 1, b'1', '2023-02-16 17:32:40', '2023-03-24 11:07:00', 0);
INSERT INTO `sys_user` VALUES (5, 3, '123', '$2a$10$EHrdCi2/daLfv4OW4BPCbeYo0Bk8HF/jAp52e705kkTJuKuLp0Kci', '123', '15521106350', '1656704949@qq.com', 'QmYTMerJcBZxgkvKrzRw2iLcPJkDLVGUEkvi3odMkZLLiA', NULL, NULL, b'1', '2023-03-11 10:05:36', '2023-03-19 16:12:26', 0);
INSERT INTO `sys_user` VALUES (6, 4, '577729618', '$2a$10$dE95riTEqbVFCPEAvcdMyeHl66w1ajqP4hoYxqawJaIbZ3mu.pJva', '李彤同', '15625110439', '577729618@qq.com', 'QmYTMerJcBZxgkvKrzRw2iLcPJkDLVGUEkvi3odMkZLLiA', NULL, NULL, b'1', '2023-03-16 10:12:26', '2023-03-19 16:12:27', 0);
INSERT INTO `sys_user` VALUES (7, 1, 'lkh', '$2a$10$pMG0ReTwKI.Suh55Kw.MquFcWAhCdioRIyK6tkO89IfbnvEAdSKWa', '123', '13247306286', 'xk9999@qq.com', 'QmYTMerJcBZxgkvKrzRw2iLcPJkDLVGUEkvi3odMkZLLiA', NULL, NULL, b'1', '2023-03-16 14:12:43', '2023-03-24 11:07:52', 0);
INSERT INTO `sys_user` VALUES (8, 1, '577729', '$2a$10$52mopNarUQ7BsDZNOGQ7tOJZ3x.R4U56hs5DxBs5RizV/5r/pfkY.', '李彤一', '15625110439', '577729618@qq.com', 'QmQUAhQgZorHZRnjDru3QoHFT8WB9yh7KnysELzQRBWRsS', '2023-03-22', NULL, b'1', '2023-03-16 16:55:32', '2023-03-24 11:13:38', 0);
INSERT INTO `sys_user` VALUES (10, 1, '1111', '$2a$10$GdhTQ0hl3g.QY7LViMzBcOsm5CHqq1CohexcLMK10ZJ00YSdwSV.i', 'zzz', '15521106350', '1656704949@qq.com', 'QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy', NULL, NULL, b'1', '2023-03-19 21:39:11', '2023-03-19 21:51:35', 1);
INSERT INTO `sys_user` VALUES (11, 1, '2222', '$2a$10$m.etVkFo/o6u.6DlNTQKJuHll5l6M6J.F7lH3l8JMQQeWtSFxeEH.', 'zzz', '15521106350', '1656704949@qq.com', 'QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy', NULL, NULL, b'1', '2023-03-19 21:40:36', '2023-03-19 21:51:34', 1);
INSERT INTO `sys_user` VALUES (12, 1, '333', '$2a$10$XKAvmEaUA3MGh47hnZ/BTeTilniv658PhDbqA7tB4l865j84BFbFe', '333', '15521106350', '1656704949@qq.com', 'QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy', NULL, NULL, b'1', '2023-03-19 21:42:43', '2023-03-19 21:51:33', 1);
INSERT INTO `sys_user` VALUES (13, 1, '444', '$2a$10$0kB1YhGdZdW372E3HTnvv.Z9ofpxwWNty/eYLrGxZPFLrQS4Amvi2', '444', '15521106350', '1656704949@qq.com', 'QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy', NULL, NULL, b'1', '2023-03-19 21:43:16', '2023-04-05 02:28:48', 1);
INSERT INTO `sys_user` VALUES (14, 1, '555', '$2a$10$21Sou8tETWzSzpz5fPNDuOD1OXDhQV.ln5jmnZsbxkyKWiTbh3Gbe', '555', '15521106350', '1656704949@qq.com', 'QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy', NULL, NULL, b'1', '2023-03-19 21:44:14', '2023-03-19 21:51:31', 1);
INSERT INTO `sys_user` VALUES (15, 1, '666', '$2a$10$g49OpNfZBbnBTirD/1dseueldaYzVMmCTIUY.a.oTweMXvIz8874.', '666', '15521106350', '1656704949@qq.com', 'QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy', NULL, NULL, b'1', '2023-03-19 21:47:28', '2023-03-19 21:51:31', 1);
INSERT INTO `sys_user` VALUES (16, 1, '777', '$2a$10$GDXVJ/9IhXbTOcEmF3HNXO/zBdFHIhFQi74qVxfsJEF8moRT7.0PG', '777', '15521106350', '1656704949@qq.com', 'QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy', NULL, NULL, b'1', '2023-03-19 21:50:26', '2023-03-24 11:08:30', 1);
INSERT INTO `sys_user` VALUES (17, 2, 'hhn', '$2a$10$M3yEqCBCkdCCJ96//vJYTupNTrr2DAhi07KI1zmIUM1fObEIe/XBO', '123', '13138664430', '791327628@qq.com', 'QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy', NULL, NULL, b'1', '2023-03-24 11:16:30', '2023-03-24 11:16:30', 0);
INSERT INTO `sys_user` VALUES (18, 1, 'aaa', '$2a$10$yrtoQpO784oBIFLpB5ymW.KzlZFLnUBQDzoPPUqD3u5huTRzuDxMW', 'zbc', '15521106350', '1656604949@qq.com', 'QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy', NULL, NULL, b'1', '2023-03-25 22:44:53', '2023-03-26 10:27:52', 0);
INSERT INTO `sys_user` VALUES (19, 1, 'roro', '$2a$10$8yBwWbGdwtSt56Tl9adideE6v3/ninU8aaiyx2w9dib06MvwokaUW', '11', '15521106350', '1656704949@qq.com', 'QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy', NULL, NULL, b'1', '2023-04-05 01:55:28', '2023-04-05 01:57:04', 0);
INSERT INTO `sys_user` VALUES (20, 1, 'aaaaaa', '$2a$10$e8tApchfXE.5vjzH4xKaUuclBzjYQmRQdpjCruViCQ/EEbv66fzua', 'zzz', '15521106350', '1656704949@qq.com', 'QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy', NULL, NULL, b'1', '2023-04-05 01:57:32', '2023-04-05 01:57:32', 0);

-- ----------------------------
-- Table structure for sys_user_key
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_key`;
CREATE TABLE `sys_user_key`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `user_id` bigint(20) NULL DEFAULT NULL COMMENT '用户ID',
  `private_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '区块链私钥',
  `public_key` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '区块链公钥',
  `address` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '区块链地址',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_key
-- ----------------------------
INSERT INTO `sys_user_key` VALUES (1, 1, '80407410d609df74fd97be77ff1a10b8b80821a7fa3bd1eb773d5d8067f9cb8a', '04fed66716505ae8b1454683dfa3cdbe4ea14c02bd1199badb9e501195e11056dc433e88dc82934dd6be12bf93537cf8a8547fb2adc507862362db60b5fe8cab6a', '0x9bd3ae811324424bf3a29fcca7a9a317b735e869');
INSERT INTO `sys_user_key` VALUES (2, 2, 'b18f12cde6f5bc80f835144353460252db22bdcba83c8a740a9c0e3bab8c4895', '04dc19c82fc1ae8180492f8bdcbeac7a2510dbc23a1f4ad8f45aacbc5a976aaa9e8ca964a4a2f9821b824a9ffc280df2138317e28cdac4d33cffd70b798d31a5d0', '0x70cdd0ddafcb7a98d296d74c15bd91176e6d8d81');
INSERT INTO `sys_user_key` VALUES (3, 3, 'dcc7831f15eec59fc9d60781759057d72879534f5a85cc8c9a08bc8ea468461f', '049af96a47b93b75b12b4e847b317a1c73cef2d0878e9ea2779e4edd3477fb59949bcd8a5f90a6de1a5bd8617d97c419b220fdce9e11a34ddfcaa40aa271046d0b', '0xb4e1a91f9be56b5b377901d11ec5dbc19f38263c');
INSERT INTO `sys_user_key` VALUES (4, 4, '334fb60abf4a0cdc3d6f7b11be2f2aad30ad5f403905ab3ec1d32f8670c70b4a', '0458633a5bc6a894338c314ec00108b76825f55460108ff28ec4c3535bf249aee86af892a2dbe517a6f6cf9120aec1865c99bace2faa2042476fc72352cada5cba', '0x8507ae71d8fcb18afbf363fdadff5f51f0d1a15a');
INSERT INTO `sys_user_key` VALUES (5, 5, '4ba3b9f7839c1a7088322a460fc0dff262d36434e4bea56d4620c8e89c49df19', '043f5d7c2642d0a475325f44baa4d5a892bbd25b41e5cf868a0a530a289dd1183b99f0404e06887ff9e08cecb28077cadc28d3367dfaf714dba57006f84811e1a0', '0x534fc40d5c47f51b34dadaf17db0e8d9f3fed12e');
INSERT INTO `sys_user_key` VALUES (6, 6, 'b99e48940775966b4e4d527e26090da4bf91b47ab34315b3ec6ea53ad29a2994', '049b9064312fab86582ec88aee9fcb5c33fe6cb0791119fac2d7d3b556ed1037a5a4568406cb50612549c17b93ba85f2d9bad4b5ef26f1e603696ad69abbbd0248', '0x37ff7fc681b5ee774fc667d82732fd6f04392e62');
INSERT INTO `sys_user_key` VALUES (7, 7, '94354c703fe341288b1855f4a5890e887a426e3a971daf53e5957f2bb7783df3', '04cae0f85af44a302a3ffa44a32fb7753b19b4f300c7569558da1f230ed501aabbbc584a44f666740290d790e8d13d655a767699775b85d1adcdf343e39c3a323e', '0x6d39db029fd2cf8dbb6ada6a7b9aa7d1ebe1fb81');
INSERT INTO `sys_user_key` VALUES (8, 8, 'b097ce464e36614b1f69bd8ca7da2cf0869df557bbfbe4c133e8a8c764713f08', '048d2aa31b2b571b2a6fb56f35a9cb0c2ffaa12c07a78a626fa46bdcb2b1932ef9124ba6e465852dae7a4a5229ee7210214085b903cfdba3fd6713347d378cc61e', '0x422616d063455bd660ce31ae40836b32c24ad4cb');
INSERT INTO `sys_user_key` VALUES (9, 10, 'b4c5bede49a68d2b171ead68d215a7747a30bf8d9292617dc50d0692e75e1ea1', '0441fd490bc45e7aff4780f82b264ba7ff7073c076b5cd21122a22267a81847303afaf99cb60848ab24b6dd0cca0dc6e9a3fc011abaa67313225845f9c7b141f1b', '0xf250cc8b3e7db743cdbe0c702593a1ef71e56e8d');
INSERT INTO `sys_user_key` VALUES (10, 11, '736a4f6e63528353580e6c484090ee2037ed0f4eda222f4774fba6f230068e02', '0492a8a527f404955bde40c603cc26d8e8f191acaa1d7af2553af0228844965a47a333f5caa729b2fbe50c6c80b15ceb0fda97a2a832a456a6aa947b54cf14d5d0', '0x68bd0deaa8734ea0b2e36134b02f6487f476c013');
INSERT INTO `sys_user_key` VALUES (11, 12, 'f94fc35721dda2ed63877412ef0b2096817b905bc6db83af2c08de252476dbd5', '046c3283e0d61d37418dcf337e4ef6751b96e53f80c4bc24c1e95da4b694621fde22be6921fab78272bbe663475739a731950e7c686d5b61573960c2fe7c513de7', '0x3525d7c5fc04aa4ccf2eecb4ca657ebedb536fc0');
INSERT INTO `sys_user_key` VALUES (12, 13, 'b26936213bdb027f7d8be5e4acc3803e81984e39ed83589a2a7ade74cbf451d8', '04aa18c2d6aeae8ccd6fcffb64434a971339f3858bd99d03ee6cd4f1fab913154e5edd8c18400add1b62580756e9c0087a9e18826f3fb38a33d45f71ca3d1fb2f8', '0x4f34f9e6839e404c8efae904624243f9a66ef0fb');
INSERT INTO `sys_user_key` VALUES (13, 14, 'a339803125a4025629f2bac3b0cb7f75b66fac862fd86e1472ef2c4cd808995e', '0483976dfafb888e6d1bb080d825c64ce6b3b25e4125679eb5127f484fa9aa38ea3dd5486ca789fbb6b2850652366fe315f1905cba1d9dec30b75a56899e0971cc', '0x2919d275b4a74ab4b95e0f4d549c07b114ab45ef');
INSERT INTO `sys_user_key` VALUES (14, 15, 'fb38e002922b2b90c0c2a6bcecafa7d99344dc870d3d083bc4410402cecc3c19', '04a37368815d86d5d29dad53f668147c5e7f12f21868bd58dad8c6801fbcf940ad26bc3e2be64404eb14ae5a84cadb9b7a85ce1c27533cc649f04c5412ef245d57', '0x4ff79c0ebcb4f2cffee2f1ec8bced56aff08da78');
INSERT INTO `sys_user_key` VALUES (15, 16, '11259ae6bb9cfc5defd4887f7ac04a98f9e02d093d842b5e49d3ff9edcba4c9e', '04f8466103d160dc3e52efb1ec3041b2953f5d7aa7c843e49f23761291ced2aced6d55d15205c8633f8a51dd211f91b61eeeea4f64f944b4fec7ff9da00d7bed95', '0x164e2d1158c4e82977ba85fb8a3b59869573a96e');
INSERT INTO `sys_user_key` VALUES (16, 17, '032291e89f610b6d727b30f8ef685d92a9a25adbcf7d762f56c770eb601a73e1', '04241005f14ca8f7e030b8716fc10826af97a4fbee0e2a934b940baae2d1c3d53b0a82309c595cea1d4ee5569f92552590ca4dc1f8202e8438969da5487fb6f802', '0x1f39ef6da263bf03a1dd63bbe4a80f5c340c6aca');
INSERT INTO `sys_user_key` VALUES (17, 18, '4d1f98fb34b848cc8d48b02f519b0dcdd927e2e744ae5dee6327ac2af12fdd04', '047628adf55da37dc5ccf613a114d7355cef8e8627a99212fb321f327f148d4f69fb8c4a4272cf0de1f7cb0a2c8782443261f6b33604f3e21bd4441e051d5edc04', '0x6641a7b846cf99dddc66b0b8612e7207b19fe436');
INSERT INTO `sys_user_key` VALUES (18, 19, 'f9f847d3b83cd4c1a94be930b504d2d86c209e1a48ed3c32ee53d1535d66a319', '0456b19c4e2b0f73c2034fef29c99ed4a6d1ccd2420fbbd9b7ab2c1703eccc28d868e3c6bc9e5f4672aabb97a695e4f74f93c9b1ffb5793c01eef802f0136cf64a', '0xbc3315bde9667dbc3f6aa668dbf20c608de77b5c');
INSERT INTO `sys_user_key` VALUES (19, 20, 'b2286602d76bd1238be2e549dc4eb7968339122c21a843122daf0cbac9cee159', '04029558013476fcc81d2ad4537938487bc66ae07bd1efa483acb7dbcc67af732d92c3e22d4be5965ae8ed3b60cb9c398698039f55589777be3d371a41ae94b85a', '0xf439546364f482d49361505d30336204bd3aceb2');

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT 'ID',
  `user_id` bigint(20) NOT NULL COMMENT '用户ID',
  `role_id` bigint(20) NOT NULL COMMENT '角色ID',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 39 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1, 1);
INSERT INTO `sys_user_role` VALUES (2, 1, 2);
INSERT INTO `sys_user_role` VALUES (3, 1, 3);
INSERT INTO `sys_user_role` VALUES (4, 2, 3);
INSERT INTO `sys_user_role` VALUES (5, 2, 1);
INSERT INTO `sys_user_role` VALUES (6, 2, 2);
INSERT INTO `sys_user_role` VALUES (7, 3, 2);
INSERT INTO `sys_user_role` VALUES (8, 4, 3);
INSERT INTO `sys_user_role` VALUES (9, 5, 2);
INSERT INTO `sys_user_role` VALUES (10, 4, 1);
INSERT INTO `sys_user_role` VALUES (11, 4, 2);
INSERT INTO `sys_user_role` VALUES (12, 6, 2);
INSERT INTO `sys_user_role` VALUES (13, 7, 3);
INSERT INTO `sys_user_role` VALUES (14, 8, 3);
INSERT INTO `sys_user_role` VALUES (23, 17, 3);
INSERT INTO `sys_user_role` VALUES (25, 17, 1);
INSERT INTO `sys_user_role` VALUES (26, 17, 2);
INSERT INTO `sys_user_role` VALUES (29, 18, 3);
INSERT INTO `sys_user_role` VALUES (30, 18, 2);
INSERT INTO `sys_user_role` VALUES (31, 19, 3);
INSERT INTO `sys_user_role` VALUES (32, 20, 3);
INSERT INTO `sys_user_role` VALUES (33, 20, 2);
INSERT INTO `sys_user_role` VALUES (34, 19, 4);
INSERT INTO `sys_user_role` VALUES (35, 8, 2);
INSERT INTO `sys_user_role` VALUES (36, 8, 4);
INSERT INTO `sys_user_role` VALUES (37, 3, 3);
INSERT INTO `sys_user_role` VALUES (38, 20, 4);

-- ----------------------------
-- Table structure for tag_pack
-- ----------------------------
DROP TABLE IF EXISTS `tag_pack`;
CREATE TABLE `tag_pack`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '标签码包ID',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '企业ID',
  `video_id` bigint(20) NULL DEFAULT NULL COMMENT '视频ID',
  `count` int(11) NULL DEFAULT NULL COMMENT '申请数量',
  `only_first` bit(1) NULL DEFAULT b'0' COMMENT '仅首次扫码可见',
  `status` bit(1) NULL DEFAULT b'1' COMMENT '标签状态：false禁用、true启用',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `deleted` int(1) NULL DEFAULT 0 COMMENT '逻辑删除：0未删除、1已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tag_pack
-- ----------------------------
INSERT INTO `tag_pack` VALUES (1, 1, 10000, 4, b'0', b'1', '2023-01-15 21:10:31', '2023-04-05 04:47:46', 0);
INSERT INTO `tag_pack` VALUES (2, 1, 10001, 1, b'0', b'1', '2023-02-14 18:18:02', '2023-04-05 04:47:46', 0);
INSERT INTO `tag_pack` VALUES (3, 1, 10002, 1, b'0', b'1', '2023-02-23 10:49:45', '2023-04-05 04:47:46', 0);
INSERT INTO `tag_pack` VALUES (4, 1, 10000, 10, b'0', b'1', '2023-03-11 10:16:41', '2023-04-05 04:47:46', 0);
INSERT INTO `tag_pack` VALUES (5, 1, 10005, 3, b'0', b'1', '2023-03-15 22:31:42', '2023-04-05 04:47:46', 0);
INSERT INTO `tag_pack` VALUES (6, 1, 10006, 3, b'0', b'1', '2023-03-16 10:50:28', '2023-04-05 04:47:46', 0);
INSERT INTO `tag_pack` VALUES (7, 1, 10006, 1, b'0', b'1', '2023-03-20 11:15:05', '2023-04-05 04:47:46', 0);
INSERT INTO `tag_pack` VALUES (8, 1, 10008, 1, b'0', b'0', '2023-03-22 15:24:17', '2023-04-05 04:47:46', 0);
INSERT INTO `tag_pack` VALUES (9, 1, 10006, 1, b'0', b'0', '2023-03-27 17:37:25', '2023-04-05 04:47:46', 0);

-- ----------------------------
-- Table structure for tag_record
-- ----------------------------
DROP TABLE IF EXISTS `tag_record`;
CREATE TABLE `tag_record`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '标签记录ID',
  `pack_id` bigint(20) NULL DEFAULT NULL COMMENT '标签码包ID',
  `code` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '防伪码UUID',
  `only_first` bit(1) NULL DEFAULT b'0' COMMENT '仅首次扫码可见',
  `status` bit(1) NULL DEFAULT b'1' COMMENT '标签状态：false禁用、true启用',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `deleted` int(1) NULL DEFAULT 0 COMMENT '逻辑删除：0未删除、1已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 26 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tag_record
-- ----------------------------
INSERT INTO `tag_record` VALUES (1, 1, 'cf67355a3333e6e143439161adc2d82e', b'0', b'1', '2023-01-15 21:10:31', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (2, 1, 'be07494e130144c5a7f6e191ebb9c6fe', b'0', b'1', '2023-01-15 21:10:31', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (3, 1, 'a1870cbe35364c3ba47ff8a2496be770', b'0', b'1', '2023-01-15 21:10:31', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (4, 1, 'fe2ca0d2b9e0455c88a30425675932d6', b'0', b'1', '2023-01-15 21:10:31', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (5, 2, 'c99ad8f3ef894066903214d1b49f2f01', b'0', b'1', '2023-02-14 18:18:02', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (6, 3, 'db23d3b781774cfeb792a62ea5e09150', b'0', b'1', '2023-02-23 10:49:45', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (7, 4, 'e1bcc237bb5c43ed9d9c3582f3de3a25', b'0', b'1', '2023-03-11 10:16:41', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (8, 4, 'fbb0265ef2c6440f94af079d49c4401c', b'0', b'1', '2023-03-11 10:16:41', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (9, 4, '4dc4d603e90444b6b082bce85e6d3493', b'0', b'1', '2023-03-11 10:16:41', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (10, 4, 'b8458796c9fd4ef6a96c1977653dc080', b'0', b'1', '2023-03-11 10:16:41', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (11, 4, '3e685006b813464b9c7202e4abc98795', b'0', b'1', '2023-03-11 10:16:41', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (12, 4, '276d0dfd0d2d452f9c125ee2e3c4599f', b'0', b'1', '2023-03-11 10:16:41', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (13, 4, '81d1afe7e40546b2acc2dc21f7df97b3', b'0', b'1', '2023-03-11 10:16:41', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (14, 4, '674cfc9eb9cb43eaabfd56655514ce0a', b'0', b'1', '2023-03-11 10:16:41', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (15, 4, '1d35ff65311e41fe96610c31bc393c97', b'0', b'1', '2023-03-11 10:16:41', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (16, 4, 'f0f113b3d1f4492896bf56b627a20952', b'0', b'1', '2023-03-11 10:16:41', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (17, 5, '0a36eb94b61d4fa29ed009770c44d35e', b'0', b'1', '2023-03-15 22:31:42', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (18, 5, '4559255c7ccc4cca85bae17151508d71', b'0', b'1', '2023-03-15 22:31:42', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (19, 5, '07369cb86904441895c169650522f180', b'0', b'1', '2023-03-15 22:31:42', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (20, 6, 'a8994438afad40678b5acfe545e09426', b'0', b'1', '2023-03-16 10:50:28', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (21, 6, '95580c4315d84c4a8b0755b0b87724e3', b'0', b'1', '2023-03-16 10:50:28', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (22, 6, '2f969cd438a8497582587125233f4e28', b'0', b'1', '2023-03-16 10:50:28', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (23, 7, '6b8f1d7dd43f4ce78a7bdba6fa818176', b'0', b'1', '2023-03-20 11:15:05', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (24, 8, 'db85d672ab3046fc8790404a9280f81b', b'0', b'0', '2023-03-22 15:24:17', '2023-04-05 04:47:51', 0);
INSERT INTO `tag_record` VALUES (25, 9, '454387cb600a4bd4beb0ecea7e94782a', b'0', b'0', '2023-03-27 17:37:25', '2023-04-05 04:47:51', 0);

-- ----------------------------
-- Table structure for tag_scan
-- ----------------------------
DROP TABLE IF EXISTS `tag_scan`;
CREATE TABLE `tag_scan`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '标签扫码ID',
  `record_id` bigint(20) NULL DEFAULT NULL COMMENT '标签记录ID',
  `ip` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT 'IP',
  `location` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '地点',
  `longitude` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '经度',
  `latitude` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '纬度',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `deleted` int(1) NULL DEFAULT 0 COMMENT '逻辑删除：0未删除、1已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 333 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of tag_scan
-- ----------------------------
INSERT INTO `tag_scan` VALUES (1, 1, '127.0.0.1', '广东', '123', '123', '2023-01-15 16:05:10', '2023-03-11 11:10:45', 0);
INSERT INTO `tag_scan` VALUES (2, 1, '123.98.104.77', '广东省深圳市', '114.06455184', '22.54845664', '2023-01-15 22:44:42', '2023-03-11 11:10:47', 0);
INSERT INTO `tag_scan` VALUES (3, 1, '127.0.0.1', '本地测试', '*', '*', '2023-01-15 22:46:47', '2023-03-11 11:10:48', 0);
INSERT INTO `tag_scan` VALUES (4, 1, '127.0.0.1', '本地测试', '*', '*', '2023-01-15 22:46:52', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (5, 1, '127.0.0.1', '本地测试', '*', '*', '2023-01-15 22:47:24', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (6, 1, '127.0.0.1', '本地测试', '*', '*', '2023-01-15 22:47:27', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (7, 1, '127.0.0.1', '本地测试', '*', '*', '2023-01-15 22:49:17', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (8, 1, '59.83.208.104', '山东省济南市', '117.02496707', '36.68278473', '2023-01-15 22:49:44', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (9, 1, '127.0.0.1', '本地测试', '*', '*', '2023-01-15 22:50:55', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (10, 1, '127.0.0.1', '本地测试', '*', '*', '2023-01-15 23:03:04', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (11, 1, '127.0.0.1', '本地测试', '*', '*', '2023-01-15 23:03:27', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (12, 1, '127.0.0.1', '本地测试', '*', '*', '2023-01-15 23:08:23', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (13, 1, '123.98.104.77', '广东省深圳市', '114.06455184', '22.54845664', '2023-01-15 23:57:08', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (14, 1, '123.98.104.77', '广东省深圳市', '114.06455184', '22.54845664', '2023-01-15 23:57:22', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (15, 1, '123.98.104.77', '广东省深圳市', '114.06455184', '22.54845664', '2023-01-15 23:58:23', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (16, 1, '123.98.104.77', '广东省深圳市', '114.06455184', '22.54845664', '2023-01-15 23:58:23', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (17, 1, '220.196.160.51', '上海市', '121.48053886', '31.23592904', '2023-01-17 03:02:08', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (18, 1, '220.196.160.84', '上海市', '121.48053886', '31.23592904', '2023-01-17 03:02:08', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (19, 1, '220.196.160.96', '上海市', '121.48053886', '31.23592904', '2023-01-17 03:02:08', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (20, 1, '220.196.160.151', '上海市', '121.48053886', '31.23592904', '2023-01-17 03:02:08', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (21, 1, '220.196.160.154', '上海市', '121.48053886', '31.23592904', '2023-01-18 01:06:04', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (22, 1, '220.196.160.151', '上海市', '121.48053886', '31.23592904', '2023-01-18 01:06:04', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (23, 1, '220.196.160.95', '上海市', '121.48053886', '31.23592904', '2023-01-18 02:42:10', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (24, 1, '220.196.160.96', '上海市', '121.48053886', '31.23592904', '2023-01-18 02:42:10', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (25, 1, '59.83.208.104', '山东省济南市', '117.02496707', '36.68278473', '2023-01-18 23:42:18', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (26, 1, '59.83.208.108', '山东省济南市', '117.02496707', '36.68278473', '2023-01-18 23:42:19', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (27, 1, '220.196.160.61', '上海市', '121.48053886', '31.23592904', '2023-01-19 21:42:28', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (28, 1, '220.196.160.117', '上海市', '121.48053886', '31.23592904', '2023-01-19 21:42:28', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (29, 1, '220.196.160.95', '上海市', '121.48053886', '31.23592904', '2023-01-19 21:42:30', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (30, 1, '220.196.160.117', '上海市', '121.48053886', '31.23592904', '2023-01-19 21:42:30', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (31, 1, '59.83.208.104', '山东省济南市', '117.02496707', '36.68278473', '2023-01-21 01:42:11', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (32, 1, '180.101.244.14', '江苏省', '119.36848894', '33.01379717', '2023-01-21 01:42:11', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (33, 1, '180.101.244.12', '江苏省', '119.36848894', '33.01379717', '2023-01-21 01:42:11', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (34, 1, '180.101.245.246', '江苏省苏州市', '120.61990712', '31.31798737', '2023-01-21 01:42:12', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (35, 1, '59.83.208.107', '山东省济南市', '117.02496707', '36.68278473', '2023-01-22 09:52:18', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (36, 1, '180.101.244.14', '江苏省', '119.36848894', '33.01379717', '2023-01-22 09:52:18', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (37, 1, '220.196.160.45', '上海市', '121.48053886', '31.23592904', '2023-01-22 09:52:19', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (38, 1, '220.196.160.51', '上海市', '121.48053886', '31.23592904', '2023-01-22 09:52:20', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (39, 1, '220.196.160.96', '上海市', '121.48053886', '31.23592904', '2023-01-23 10:10:03', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (40, 1, '220.196.160.95', '上海市', '121.48053886', '31.23592904', '2023-01-23 10:10:03', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (41, 1, '220.196.160.65', '上海市', '121.48053886', '31.23592904', '2023-01-24 09:16:57', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (42, 1, '220.196.160.96', '上海市', '121.48053886', '31.23592904', '2023-01-24 09:16:57', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (43, 1, '180.101.245.249', '江苏省苏州市', '120.61990712', '31.31798737', '2023-01-24 09:16:57', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (44, 1, '180.101.245.247', '江苏省苏州市', '120.61990712', '31.31798737', '2023-01-24 09:16:58', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (45, 1, '220.196.160.73', '上海市', '121.48053886', '31.23592904', '2023-01-25 11:32:16', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (46, 1, '220.196.160.101', '上海市', '121.48053886', '31.23592904', '2023-01-25 11:32:16', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (47, 1, '180.101.245.248', '江苏省苏州市', '120.61990712', '31.31798737', '2023-01-27 12:33:34', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (48, 1, '180.101.245.250', '江苏省苏州市', '120.61990712', '31.31798737', '2023-01-27 12:33:34', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (49, 1, '180.101.245.246', '江苏省苏州市', '120.61990712', '31.31798737', '2023-01-28 18:52:32', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (50, 1, '59.83.208.107', '山东省济南市', '117.02496707', '36.68278473', '2023-01-28 18:52:32', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (51, 1, '220.196.160.61', '上海市', '121.48053886', '31.23592904', '2023-01-29 21:53:43', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (52, 1, '220.196.160.151', '上海市', '121.48053886', '31.23592904', '2023-01-29 21:53:43', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (53, 1, '220.196.160.154', '上海市', '121.48053886', '31.23592904', '2023-01-31 01:12:13', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (54, 1, '220.196.160.45', '上海市', '121.48053886', '31.23592904', '2023-01-31 01:12:14', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (55, 1, '220.196.160.146', '上海市', '121.48053886', '31.23592904', '2023-02-01 03:15:59', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (56, 1, '220.196.160.84', '上海市', '121.48053886', '31.23592904', '2023-02-02 07:22:40', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (57, 1, '180.101.245.250', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-03 03:02:41', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (58, 1, '59.83.208.103', '山东省济南市', '117.02496707', '36.68278473', '2023-02-03 03:02:42', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (59, 1, '220.196.160.95', '上海市', '121.48053886', '31.23592904', '2023-02-04 02:23:03', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (60, 1, '220.196.160.73', '上海市', '121.48053886', '31.23592904', '2023-02-05 04:39:00', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (61, 1, '113.125.134.243', '山东省济南市', '117.02496707', '36.68278473', '2023-02-05 10:34:26', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (62, 1, '220.196.160.124', '上海市', '121.48053886', '31.23592904', '2023-02-05 10:37:19', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (63, 1, '119.59.227.129', '广东省深圳市', '114.06455184', '22.54845664', '2023-02-05 15:36:40', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (64, 1, '119.59.227.129', '广东省深圳市', '114.06455184', '22.54845664', '2023-02-05 19:35:50', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (65, 1, '120.239.158.23', '广东省肇庆市', '112.47148894', '23.05288877', '2023-02-05 20:25:29', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (66, 1, '120.239.158.23', '广东省肇庆市', '112.47148894', '23.05288877', '2023-02-05 20:25:29', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (67, 1, '119.59.227.129', '广东省深圳市', '114.06455184', '22.54845664', '2023-02-05 20:25:45', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (68, 1, '220.196.160.75', '上海市', '121.48053886', '31.23592904', '2023-02-06 03:22:12', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (69, 1, '220.196.160.73', '上海市', '121.48053886', '31.23592904', '2023-02-06 03:22:12', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (70, 1, '59.83.208.105', '山东省济南市', '117.02496707', '36.68278473', '2023-02-07 04:06:35', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (71, 1, '180.101.245.247', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-07 04:06:35', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (72, 1, '220.196.160.96', '上海市', '121.48053886', '31.23592904', '2023-02-08 00:58:21', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (73, 1, '220.196.160.84', '上海市', '121.48053886', '31.23592904', '2023-02-08 00:58:21', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (74, 1, '220.196.160.53', '上海市', '121.48053886', '31.23592904', '2023-02-08 00:58:21', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (75, 1, '220.196.160.154', '上海市', '121.48053886', '31.23592904', '2023-02-08 00:58:21', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (76, 1, '180.101.245.248', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-09 01:42:36', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (77, 1, '180.101.244.14', '江苏省', '119.36848894', '33.01379717', '2023-02-09 01:42:36', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (78, 1, '180.101.245.247', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-10 01:52:13', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (79, 1, '180.101.245.246', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-10 01:52:13', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (80, 1, '218.17.26.194', '广东省深圳市', '114.06455184', '22.54845664', '2023-02-10 18:59:55', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (81, 1, '218.17.26.194', '广东省深圳市', '114.06455184', '22.54845664', '2023-02-10 18:59:55', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (82, 1, '220.196.160.53', '上海市', '121.48053886', '31.23592904', '2023-02-10 23:14:01', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (83, 1, '220.196.160.95', '上海市', '121.48053886', '31.23592904', '2023-02-10 23:14:01', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (84, 1, '180.101.244.11', '江苏省', '119.36848894', '33.01379717', '2023-02-10 23:35:16', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (85, 1, '220.196.160.96', '上海市', '121.48053886', '31.23592904', '2023-02-14 03:32:11', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (86, 1, '180.101.244.11', '江苏省南京市', '118.80242172', '32.06465289', '2023-02-14 03:32:12', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (87, 1, '180.101.245.249', '江苏省南京市', '118.80242172', '32.06465289', '2023-02-14 03:32:12', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (88, 1, '220.196.160.101', '上海市', '121.48053886', '31.23592904', '2023-02-14 03:32:12', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (89, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 10:45:41', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (90, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 10:45:41', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (91, 1, '42.236.10.114', '河南省郑州市', '113.63141921', '34.75343885', '2023-02-14 10:45:52', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (92, 1, '42.236.10.114', '河南省郑州市', '113.63141921', '34.75343885', '2023-02-14 10:45:53', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (93, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 10:45:54', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (94, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 17:54:22', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (95, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 17:54:23', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (96, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 17:54:31', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (97, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 17:54:31', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (98, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 17:54:32', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (99, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 17:54:33', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (100, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 17:54:33', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (101, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 17:54:34', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (102, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 17:54:34', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (103, 1, '113.68.65.73', '广东省广州市', '113.27143134', '23.13533631', '2023-02-14 17:54:35', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (105, 1, '59.83.208.105', '山东省济南市', '117.02496707', '36.68278473', '2023-02-15 04:32:12', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (106, 1, '180.101.244.14', '江苏省南京市', '118.80242172', '32.06465289', '2023-02-15 04:32:12', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (107, 1, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-02-15 14:51:53', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (108, 1, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-02-15 14:51:53', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (109, 1, '220.196.160.76', '上海市', '121.48053886', '31.23592904', '2023-02-15 14:57:08', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (110, 1, '112.96.102.168', '广东省广州市', '113.27143134', '23.13533631', '2023-02-15 15:36:52', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (111, 1, '59.83.208.106', '山东省济南市', '117.02496707', '36.68278473', '2023-02-16 04:12:09', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (112, 1, '59.83.208.106', '山东省济南市', '117.02496707', '36.68278473', '2023-02-16 04:12:10', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (113, 1, '180.101.244.12', '江苏省', '119.36848894', '33.01379717', '2023-02-17 02:50:06', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (114, 1, '180.101.244.14', '江苏省', '119.36848894', '33.01379717', '2023-02-17 02:50:06', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (115, 1, '220.196.160.124', '上海市', '121.48053886', '31.23592904', '2023-02-17 04:42:09', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (116, 1, '220.196.160.51', '上海市', '121.48053886', '31.23592904', '2023-02-17 04:42:09', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (117, 1, '220.196.160.61', '上海市', '121.48053886', '31.23592904', '2023-02-18 20:42:28', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (118, 1, '220.196.160.53', '上海市', '121.48053886', '31.23592904', '2023-02-18 20:42:28', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (119, 1, '220.196.160.101', '上海市', '121.48053886', '31.23592904', '2023-02-18 20:42:29', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (120, 1, '220.196.160.146', '上海市', '121.48053886', '31.23592904', '2023-02-18 20:42:29', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (121, 1, '180.101.245.249', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-20 00:13:01', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (122, 1, '180.101.245.247', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-20 00:13:01', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (123, 1, '180.101.245.252', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-20 21:50:45', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (124, 1, '180.101.245.249', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-20 21:50:45', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (125, 1, '58.248.179.204', '广东省广州市', '113.27143134', '23.13533631', '2023-02-21 09:40:03', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (126, 1, '223.104.67.67', '广东省广州市', '113.27143134', '23.13533631', '2023-02-21 10:36:24', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (127, 1, '223.104.67.67', '广东省广州市', '113.27143134', '23.13533631', '2023-02-21 10:36:24', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (128, 1, '223.104.67.67', '广东省广州市', '113.27143134', '23.13533631', '2023-02-21 10:44:49', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (129, 1, '223.104.67.67', '广东省广州市', '113.27143134', '23.13533631', '2023-02-21 10:44:49', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (130, 1, '27.115.124.6', '上海市', '121.48053886', '31.23592904', '2023-02-21 10:46:44', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (131, 1, '27.115.124.109', '上海市', '121.48053886', '31.23592904', '2023-02-21 10:46:45', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (132, 1, '180.101.245.247', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-21 21:33:40', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (133, 1, '180.101.245.246', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-21 21:33:40', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (134, 1, '220.196.160.146', '上海市', '121.48053886', '31.23592904', '2023-02-22 19:32:19', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (135, 1, '220.196.160.83', '上海市', '121.48053886', '31.23592904', '2023-02-22 19:32:19', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (136, 1, '113.68.66.101', '广东省广州市', '113.27143134', '23.13533631', '2023-02-23 11:24:38', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (137, 1, '113.68.66.101', '广东省广州市', '113.27143134', '23.13533631', '2023-02-23 11:24:39', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (138, 1, '113.68.66.101', '广东省广州市', '113.27143134', '23.13533631', '2023-02-23 11:24:47', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (139, 1, '113.68.66.101', '广东省广州市', '113.27143134', '23.13533631', '2023-02-23 11:24:58', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (140, 1, '180.101.245.250', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-23 11:28:52', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (141, 1, '180.101.245.248', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-23 11:28:53', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (142, 1, '113.68.66.101', '广东省广州市', '113.27143134', '23.13533631', '2023-02-23 14:16:21', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (143, 1, '220.196.160.51', '上海市', '121.48053886', '31.23592904', '2023-02-23 23:22:16', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (144, 1, '220.196.160.61', '上海市', '121.48053886', '31.23592904', '2023-02-23 23:22:16', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (145, 1, '180.101.245.251', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-24 22:42:39', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (146, 1, '59.83.208.104', '山东省济南市', '117.02496707', '36.68278473', '2023-02-24 22:42:39', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (147, 1, '180.101.245.250', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-25 22:22:51', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (148, 1, '180.101.245.249', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-25 22:22:51', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (149, 1, '180.101.245.251', '江苏省苏州市', '120.61990712', '31.31798737', '2023-02-26 20:02:28', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (150, 1, '59.83.208.104', '山东省济南市', '117.02496707', '36.68278473', '2023-02-26 20:02:28', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (151, 1, '59.83.208.106', '山东省济南市', '117.02496707', '36.68278473', '2023-02-26 20:02:29', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (152, 1, '180.101.244.15', '江苏省', '119.36848894', '33.01379717', '2023-02-26 20:02:29', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (153, 1, '180.101.244.13', '江苏省', '119.36848894', '33.01379717', '2023-02-27 22:13:21', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (154, 1, '180.101.244.12', '江苏省', '119.36848894', '33.01379717', '2023-02-27 22:13:21', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (155, 1, '220.196.160.95', '上海市', '121.48053886', '31.23592904', '2023-03-01 01:13:37', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (156, 1, '220.196.160.75', '上海市', '121.48053886', '31.23592904', '2023-03-01 01:13:37', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (157, 1, '220.196.160.154', '上海市', '121.48053886', '31.23592904', '2023-03-01 23:12:57', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (158, 1, '220.196.160.95', '上海市', '121.48053886', '31.23592904', '2023-03-01 23:12:57', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (159, 1, '180.101.244.15', '江苏省', '119.36848894', '33.01379717', '2023-03-03 02:22:15', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (160, 1, '180.101.244.13', '江苏省', '119.36848894', '33.01379717', '2023-03-03 02:22:15', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (161, 1, '180.101.244.11', '江苏省', '119.36848894', '33.01379717', '2023-03-05 01:02:11', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (162, 1, '180.101.245.252', '江苏省苏州市', '120.61990712', '31.31798737', '2023-03-05 01:02:11', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (163, 1, '220.196.160.84', '上海市', '121.48053886', '31.23592904', '2023-03-05 01:02:12', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (164, 1, '220.196.160.51', '上海市', '121.48053886', '31.23592904', '2023-03-05 01:02:13', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (165, 1, '220.196.160.146', '上海市', '121.48053886', '31.23592904', '2023-03-06 01:22:20', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (166, 1, '220.196.160.146', '上海市', '121.48053886', '31.23592904', '2023-03-06 01:22:20', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (167, 1, '180.101.244.12', '江苏省', '119.36848894', '33.01379717', '2023-03-07 03:22:16', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (168, 1, '59.83.208.107', '山东省济南市', '117.02496707', '36.68278473', '2023-03-07 03:22:17', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (169, 1, '180.101.245.251', '江苏省苏州市', '120.61990712', '31.31798737', '2023-03-08 06:56:03', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (170, 1, '180.101.244.13', '江苏省', '119.36848894', '33.01379717', '2023-03-08 06:56:04', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (171, 1, '59.83.208.105', '山东省济南市', '117.02496707', '36.68278473', '2023-03-08 06:56:04', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (172, 1, '180.101.244.16', '江苏省', '119.36848894', '33.01379717', '2023-03-08 06:56:04', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (173, 1, '180.101.244.12', '江苏省', '119.36848894', '33.01379717', '2023-03-09 03:22:10', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (174, 1, '180.101.244.16', '江苏省', '119.36848894', '33.01379717', '2023-03-09 03:22:11', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (175, 1, '220.196.160.101', '上海市', '121.48053886', '31.23592904', '2023-03-09 03:22:12', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (176, 1, '220.196.160.75', '上海市', '121.48053886', '31.23592904', '2023-03-09 03:22:13', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (177, 1, '180.101.245.251', '江苏省苏州市', '120.61990712', '31.31798737', '2023-03-10 02:32:15', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (178, 1, '59.83.208.108', '山东省济南市', '117.02496707', '36.68278473', '2023-03-10 02:32:15', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (179, 1, '220.196.160.96', '上海市', '121.48053886', '31.23592904', '2023-03-11 06:32:09', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (180, 1, '220.196.160.146', '上海市', '121.48053886', '31.23592904', '2023-03-11 06:32:09', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (181, 1, '119.59.230.112', '广东省深圳市', '114.06455184', '22.54845664', '2023-03-11 09:44:00', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (182, 1, '180.101.244.11', '江苏省', '119.36848894', '33.01379717', '2023-03-11 09:45:58', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (183, 1, '119.59.230.112', '广东省深圳市', '114.06455184', '22.54845664', '2023-03-11 10:20:45', '2023-03-11 11:11:54', 0);
INSERT INTO `tag_scan` VALUES (184, 1, '220.196.160.51', '上海市', '121.48053886', '31.23592904', '2023-03-12 06:02:11', '2023-03-12 06:02:11', 0);
INSERT INTO `tag_scan` VALUES (185, 1, '220.196.160.75', '上海市', '121.48053886', '31.23592904', '2023-03-12 06:02:11', '2023-03-12 06:02:11', 0);
INSERT INTO `tag_scan` VALUES (186, 1, '220.196.160.95', '上海市', '121.48053886', '31.23592904', '2023-03-12 06:02:13', '2023-03-12 06:02:13', 0);
INSERT INTO `tag_scan` VALUES (187, 1, '220.196.160.144', '上海市', '121.48053886', '31.23592904', '2023-03-12 06:02:13', '2023-03-12 06:02:13', 0);
INSERT INTO `tag_scan` VALUES (188, 1, '220.196.160.96', '上海市', '121.48053886', '31.23592904', '2023-03-13 01:02:11', '2023-03-13 01:02:11', 0);
INSERT INTO `tag_scan` VALUES (189, 1, '220.196.160.117', '上海市', '121.48053886', '31.23592904', '2023-03-13 01:02:12', '2023-03-13 01:02:12', 0);
INSERT INTO `tag_scan` VALUES (190, 1, '220.196.160.51', '上海市', '121.48053886', '31.23592904', '2023-03-14 00:54:40', '2023-03-14 00:54:40', 0);
INSERT INTO `tag_scan` VALUES (191, 1, '220.196.160.96', '上海市', '121.48053886', '31.23592904', '2023-03-14 00:54:40', '2023-03-14 00:54:40', 0);
INSERT INTO `tag_scan` VALUES (192, 1, '220.196.160.73', '上海市', '121.48053886', '31.23592904', '2023-03-14 22:33:12', '2023-03-14 22:33:12', 0);
INSERT INTO `tag_scan` VALUES (193, 1, '220.196.160.51', '上海市', '121.48053886', '31.23592904', '2023-03-14 22:33:12', '2023-03-14 22:33:12', 0);
INSERT INTO `tag_scan` VALUES (194, 1, '59.83.208.103', '山东省济南市', '117.02496707', '36.68278473', '2023-03-15 20:33:56', '2023-03-15 20:33:56', 0);
INSERT INTO `tag_scan` VALUES (195, 1, '59.83.208.107', '山东省济南市', '117.02496707', '36.68278473', '2023-03-15 20:33:56', '2023-03-15 20:33:56', 0);
INSERT INTO `tag_scan` VALUES (196, 1, '223.104.76.170', '广东省广州市', '113.27143134', '23.13533631', '2023-03-15 22:30:18', '2023-03-15 22:30:18', 0);
INSERT INTO `tag_scan` VALUES (197, 1, '223.104.76.170', '广东省广州市', '113.27143134', '23.13533631', '2023-03-15 22:30:19', '2023-03-15 22:30:19', 0);
INSERT INTO `tag_scan` VALUES (198, 1, '223.104.76.170', '广东省广州市', '113.27143134', '23.13533631', '2023-03-15 22:30:28', '2023-03-15 22:30:28', 0);
INSERT INTO `tag_scan` VALUES (199, 1, '223.104.76.170', '广东省广州市', '113.27143134', '23.13533631', '2023-03-15 22:30:29', '2023-03-15 22:30:29', 0);
INSERT INTO `tag_scan` VALUES (200, 1, '223.104.76.170', '广东省广州市', '113.27143134', '23.13533631', '2023-03-15 22:30:48', '2023-03-15 22:30:48', 0);
INSERT INTO `tag_scan` VALUES (201, 1, '223.104.76.170', '广东省广州市', '113.27143134', '23.13533631', '2023-03-15 22:30:53', '2023-03-15 22:30:53', 0);
INSERT INTO `tag_scan` VALUES (202, 15, '223.104.76.170', '广东省广州市', '113.27143134', '23.13533631', '2023-03-15 22:31:07', '2023-03-15 22:31:07', 0);
INSERT INTO `tag_scan` VALUES (204, 1, '27.115.124.6', '上海市', '121.48053886', '31.23592904', '2023-03-15 22:32:01', '2023-03-15 22:32:01', 0);
INSERT INTO `tag_scan` VALUES (205, 1, '27.115.124.45', '上海市', '121.48053886', '31.23592904', '2023-03-15 22:32:02', '2023-03-15 22:32:02', 0);
INSERT INTO `tag_scan` VALUES (207, 17, '223.104.76.170', '广东省广州市', '113.27143134', '23.13533631', '2023-03-15 22:34:14', '2023-03-15 22:34:14', 0);
INSERT INTO `tag_scan` VALUES (208, 17, '223.104.76.170', '广东省广州市', '113.27143134', '23.13533631', '2023-03-15 22:35:21', '2023-03-15 22:35:21', 0);
INSERT INTO `tag_scan` VALUES (209, 17, '223.104.76.170', '广东省广州市', '113.27143134', '23.13533631', '2023-03-15 22:35:21', '2023-03-15 22:35:21', 0);
INSERT INTO `tag_scan` VALUES (210, 22, '223.104.76.237', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:50:49', '2023-03-16 10:50:49', 0);
INSERT INTO `tag_scan` VALUES (211, 22, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:51:04', '2023-03-16 10:51:04', 0);
INSERT INTO `tag_scan` VALUES (212, 22, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:51:04', '2023-03-16 10:51:04', 0);
INSERT INTO `tag_scan` VALUES (213, 22, '112.96.199.72', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:51:31', '2023-03-16 10:51:31', 0);
INSERT INTO `tag_scan` VALUES (214, 22, '112.96.199.72', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:51:31', '2023-03-16 10:51:31', 0);
INSERT INTO `tag_scan` VALUES (215, 22, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:52:12', '2023-03-16 10:52:12', 0);
INSERT INTO `tag_scan` VALUES (216, 21, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:52:40', '2023-03-16 10:52:40', 0);
INSERT INTO `tag_scan` VALUES (217, 21, '223.104.76.237', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:52:48', '2023-03-16 10:52:48', 0);
INSERT INTO `tag_scan` VALUES (218, 21, '223.104.76.237', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:53:33', '2023-03-16 10:53:33', 0);
INSERT INTO `tag_scan` VALUES (219, 21, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:53:37', '2023-03-16 10:53:37', 0);
INSERT INTO `tag_scan` VALUES (220, 21, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:53:37', '2023-03-16 10:53:37', 0);
INSERT INTO `tag_scan` VALUES (221, 21, '112.96.199.72', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:54:02', '2023-03-16 10:54:02', 0);
INSERT INTO `tag_scan` VALUES (222, 21, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:54:50', '2023-03-16 10:54:50', 0);
INSERT INTO `tag_scan` VALUES (223, 20, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:57:40', '2023-03-16 10:57:40', 0);
INSERT INTO `tag_scan` VALUES (224, 20, '112.96.48.113', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:57:45', '2023-03-16 10:57:45', 0);
INSERT INTO `tag_scan` VALUES (225, 20, '112.96.48.113', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:57:45', '2023-03-16 10:57:45', 0);
INSERT INTO `tag_scan` VALUES (226, 22, '112.96.199.72', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:59:24', '2023-03-16 10:59:24', 0);
INSERT INTO `tag_scan` VALUES (227, 22, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:59:33', '2023-03-16 10:59:33', 0);
INSERT INTO `tag_scan` VALUES (228, 22, '220.196.160.125', '上海市', '121.48053886', '31.23592904', '2023-03-16 10:59:43', '2023-03-16 10:59:43', 0);
INSERT INTO `tag_scan` VALUES (229, 22, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 10:59:48', '2023-03-16 10:59:48', 0);
INSERT INTO `tag_scan` VALUES (230, 20, '223.104.76.237', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 11:24:45', '2023-03-16 11:24:45', 0);
INSERT INTO `tag_scan` VALUES (231, 20, '223.104.76.237', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 11:24:46', '2023-03-16 11:24:46', 0);
INSERT INTO `tag_scan` VALUES (232, 1, '220.196.160.124', '上海市', '121.48053886', '31.23592904', '2023-03-16 19:14:57', '2023-03-16 19:14:57', 0);
INSERT INTO `tag_scan` VALUES (233, 1, '220.196.160.76', '上海市', '121.48053886', '31.23592904', '2023-03-16 19:14:57', '2023-03-16 19:14:57', 0);
INSERT INTO `tag_scan` VALUES (234, 22, '223.104.76.237', '广东省广州市', '113.27143134', '23.13533631', '2023-03-16 20:52:32', '2023-03-16 20:52:32', 0);
INSERT INTO `tag_scan` VALUES (235, 1, '220.196.160.51', '上海市', '121.48053886', '31.23592904', '2023-03-17 17:04:22', '2023-03-17 17:04:22', 0);
INSERT INTO `tag_scan` VALUES (236, 1, '220.196.160.151', '上海市', '121.48053886', '31.23592904', '2023-03-17 17:04:22', '2023-03-17 17:04:22', 0);
INSERT INTO `tag_scan` VALUES (237, 20, '58.248.179.144', '广东省广州市', '113.27143134', '23.13533631', '2023-03-17 23:20:34', '2023-03-17 23:20:34', 0);
INSERT INTO `tag_scan` VALUES (238, 20, '58.248.179.144', '广东省广州市', '113.27143134', '23.13533631', '2023-03-17 23:20:34', '2023-03-17 23:20:34', 0);
INSERT INTO `tag_scan` VALUES (239, 22, '112.96.48.36', '广东省广州市', '113.27143134', '23.13533631', '2023-03-17 23:23:46', '2023-03-17 23:23:46', 0);
INSERT INTO `tag_scan` VALUES (240, 22, '112.96.48.36', '广东省广州市', '113.27143134', '23.13533631', '2023-03-17 23:23:48', '2023-03-17 23:23:48', 0);
INSERT INTO `tag_scan` VALUES (241, 1, '180.101.245.246', '江苏省苏州市', '120.61990712', '31.31798737', '2023-03-19 10:31:56', '2023-03-19 10:31:56', 0);
INSERT INTO `tag_scan` VALUES (242, 1, '59.83.208.104', '山东省济南市', '117.02496707', '36.68278473', '2023-03-19 10:31:57', '2023-03-19 10:31:57', 0);
INSERT INTO `tag_scan` VALUES (243, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:35:53', '2023-03-19 13:35:53', 0);
INSERT INTO `tag_scan` VALUES (244, 1, '119.59.230.112', '广东省深圳市', '114.06455184', '22.54845664', '2023-03-19 13:36:47', '2023-03-19 13:36:47', 0);
INSERT INTO `tag_scan` VALUES (245, 22, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:37:31', '2023-03-19 13:37:31', 0);
INSERT INTO `tag_scan` VALUES (246, 22, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:39:17', '2023-03-19 13:39:17', 0);
INSERT INTO `tag_scan` VALUES (247, 1, '119.59.230.112', '广东省深圳市', '114.06455184', '22.54845664', '2023-03-19 13:39:38', '2023-03-19 13:39:38', 0);
INSERT INTO `tag_scan` VALUES (248, 22, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:39:46', '2023-03-19 13:39:46', 0);
INSERT INTO `tag_scan` VALUES (249, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:39:59', '2023-03-19 13:39:59', 0);
INSERT INTO `tag_scan` VALUES (250, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:40:23', '2023-03-19 13:40:23', 0);
INSERT INTO `tag_scan` VALUES (251, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:40:25', '2023-03-19 13:40:25', 0);
INSERT INTO `tag_scan` VALUES (252, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:40:30', '2023-03-19 13:40:30', 0);
INSERT INTO `tag_scan` VALUES (253, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:41:34', '2023-03-19 13:41:34', 0);
INSERT INTO `tag_scan` VALUES (254, 22, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:41:37', '2023-03-19 13:41:37', 0);
INSERT INTO `tag_scan` VALUES (255, 1, '119.59.230.112', '广东省深圳市', '114.06455184', '22.54845664', '2023-03-19 13:41:50', '2023-03-19 13:41:50', 0);
INSERT INTO `tag_scan` VALUES (256, 22, '119.59.230.112', '广东省深圳市', '114.06455184', '22.54845664', '2023-03-19 13:41:57', '2023-03-19 13:41:57', 0);
INSERT INTO `tag_scan` VALUES (257, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:42:09', '2023-03-19 13:42:09', 0);
INSERT INTO `tag_scan` VALUES (258, 22, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:46:08', '2023-03-19 13:46:08', 0);
INSERT INTO `tag_scan` VALUES (259, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:46:08', '2023-03-19 13:46:08', 0);
INSERT INTO `tag_scan` VALUES (260, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:46:10', '2023-03-19 13:46:10', 0);
INSERT INTO `tag_scan` VALUES (261, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:46:19', '2023-03-19 13:46:19', 0);
INSERT INTO `tag_scan` VALUES (262, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:49:24', '2023-03-19 13:49:24', 0);
INSERT INTO `tag_scan` VALUES (263, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:49:39', '2023-03-19 13:49:39', 0);
INSERT INTO `tag_scan` VALUES (264, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:57:06', '2023-03-19 13:57:06', 0);
INSERT INTO `tag_scan` VALUES (265, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:58:01', '2023-03-19 13:58:01', 0);
INSERT INTO `tag_scan` VALUES (266, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:58:05', '2023-03-19 13:58:05', 0);
INSERT INTO `tag_scan` VALUES (267, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 13:58:31', '2023-03-19 13:58:31', 0);
INSERT INTO `tag_scan` VALUES (268, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 14:01:50', '2023-03-19 14:01:50', 0);
INSERT INTO `tag_scan` VALUES (269, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 14:01:51', '2023-03-19 14:01:51', 0);
INSERT INTO `tag_scan` VALUES (270, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 14:08:37', '2023-03-19 14:08:37', 0);
INSERT INTO `tag_scan` VALUES (271, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 14:09:05', '2023-03-19 14:09:05', 0);
INSERT INTO `tag_scan` VALUES (272, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 14:11:26', '2023-03-19 14:11:26', 0);
INSERT INTO `tag_scan` VALUES (273, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 14:15:01', '2023-03-19 14:15:01', 0);
INSERT INTO `tag_scan` VALUES (274, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 14:15:50', '2023-03-19 14:15:50', 0);
INSERT INTO `tag_scan` VALUES (275, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 14:16:10', '2023-03-19 14:16:10', 0);
INSERT INTO `tag_scan` VALUES (276, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 14:16:21', '2023-03-19 14:16:21', 0);
INSERT INTO `tag_scan` VALUES (277, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 14:16:25', '2023-03-19 14:16:25', 0);
INSERT INTO `tag_scan` VALUES (278, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 16:46:05', '2023-03-19 16:46:05', 0);
INSERT INTO `tag_scan` VALUES (279, 1, '127.0.0.1', '本地测试', '*', '*', '2023-03-19 16:46:29', '2023-03-19 16:46:29', 0);
INSERT INTO `tag_scan` VALUES (280, 1, '119.59.230.112', '广东省深圳市', '114.06455184', '22.54845664', '2023-03-19 17:22:04', '2023-03-19 17:22:04', 0);
INSERT INTO `tag_scan` VALUES (281, 22, '119.59.230.112', '广东省深圳市', '114.06455184', '22.54845664', '2023-03-19 17:44:45', '2023-03-19 17:44:45', 0);
INSERT INTO `tag_scan` VALUES (282, 1, '119.59.230.112', '广东省深圳市', '114.06455184', '22.54845664', '2023-03-19 21:33:49', '2023-03-19 21:33:49', 0);
INSERT INTO `tag_scan` VALUES (283, 1, '119.59.230.112', '广东省深圳市', '114.06455184', '22.54845664', '2023-03-19 21:33:54', '2023-03-19 21:33:54', 0);
INSERT INTO `tag_scan` VALUES (284, 1, '119.59.230.112', '广东省深圳市', '114.06455184', '22.54845664', '2023-03-19 21:33:59', '2023-03-19 21:33:59', 0);
INSERT INTO `tag_scan` VALUES (285, 1, '220.196.160.83', '上海市', '121.48053886', '31.23592904', '2023-03-19 23:32:31', '2023-03-19 23:32:31', 0);
INSERT INTO `tag_scan` VALUES (286, 1, '220.196.160.95', '上海市', '121.48053886', '31.23592904', '2023-03-19 23:32:31', '2023-03-19 23:32:31', 0);
INSERT INTO `tag_scan` VALUES (287, 1, '59.83.208.105', '山东省济南市', '117.02496707', '36.68278473', '2023-03-20 04:58:34', '2023-03-20 04:58:34', 0);
INSERT INTO `tag_scan` VALUES (288, 1, '180.101.245.252', '江苏省苏州市', '120.61990712', '31.31798737', '2023-03-20 04:58:34', '2023-03-20 04:58:34', 0);
INSERT INTO `tag_scan` VALUES (289, 20, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-20 16:39:34', '2023-03-20 16:39:34', 0);
INSERT INTO `tag_scan` VALUES (290, 1, '220.196.160.101', '上海市', '121.48053886', '31.23592904', '2023-03-20 21:53:07', '2023-03-20 21:53:07', 0);
INSERT INTO `tag_scan` VALUES (291, 1, '220.196.160.151', '上海市', '121.48053886', '31.23592904', '2023-03-20 21:53:07', '2023-03-20 21:53:07', 0);
INSERT INTO `tag_scan` VALUES (292, 1, '180.101.245.248', '江苏省苏州市', '120.61990712', '31.31798737', '2023-03-21 07:17:53', '2023-03-21 07:17:53', 0);
INSERT INTO `tag_scan` VALUES (293, 1, '180.101.245.250', '江苏省苏州市', '120.61990712', '31.31798737', '2023-03-21 07:17:54', '2023-03-21 07:17:54', 0);
INSERT INTO `tag_scan` VALUES (294, 1, '113.68.66.0', '广东省广州市', '113.27143134', '23.13533631', '2023-03-21 10:13:14', '2023-03-21 10:13:14', 0);
INSERT INTO `tag_scan` VALUES (295, 1, '113.68.66.0', '广东省广州市', '113.27143134', '23.13533631', '2023-03-21 10:13:14', '2023-03-21 10:13:14', 0);
INSERT INTO `tag_scan` VALUES (296, 1, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-21 10:26:36', '2023-03-21 10:26:36', 0);
INSERT INTO `tag_scan` VALUES (297, 1, '183.238.77.200', '广东省广州市', '113.27143134', '23.13533631', '2023-03-21 10:26:36', '2023-03-21 10:26:36', 0);
INSERT INTO `tag_scan` VALUES (298, 23, '223.104.67.183', '广东省广州市', '113.27143134', '23.13533631', '2023-03-21 17:21:18', '2023-03-21 17:21:18', 0);
INSERT INTO `tag_scan` VALUES (299, 23, '223.104.67.183', '广东省广州市', '113.27143134', '23.13533631', '2023-03-21 17:22:50', '2023-03-21 17:22:50', 0);
INSERT INTO `tag_scan` VALUES (300, 23, '223.104.67.183', '广东省广州市', '113.27143134', '23.13533631', '2023-03-21 17:26:15', '2023-03-21 17:26:15', 0);
INSERT INTO `tag_scan` VALUES (301, 1, '220.196.160.45', '上海市', '121.48053886', '31.23592904', '2023-03-22 00:12:18', '2023-03-22 00:12:18', 0);
INSERT INTO `tag_scan` VALUES (302, 1, '220.196.160.45', '上海市', '121.48053886', '31.23592904', '2023-03-22 00:12:18', '2023-03-22 00:12:18', 0);
INSERT INTO `tag_scan` VALUES (303, 24, '223.104.76.208', '广东省广州市', '113.27143134', '23.13533631', '2023-03-22 15:26:42', '2023-03-22 15:26:42', 0);
INSERT INTO `tag_scan` VALUES (304, 24, '223.104.76.208', '广东省广州市', '113.27143134', '23.13533631', '2023-03-22 15:37:47', '2023-03-22 15:37:47', 0);
INSERT INTO `tag_scan` VALUES (305, 24, '112.96.199.166', '广东省广州市', '113.27143134', '23.13533631', '2023-03-22 15:37:55', '2023-03-22 15:37:55', 0);
INSERT INTO `tag_scan` VALUES (306, 24, '58.248.179.144', '广东省广州市', '113.27143134', '23.13533631', '2023-03-22 22:14:52', '2023-03-22 22:14:52', 0);
INSERT INTO `tag_scan` VALUES (307, 24, '58.248.179.144', '广东省广州市', '113.27143134', '23.13533631', '2023-03-22 22:16:29', '2023-03-22 22:16:29', 0);
INSERT INTO `tag_scan` VALUES (308, 1, '180.101.245.250', '江苏省苏州市', '120.61990712', '31.31798737', '2023-03-22 22:22:36', '2023-03-22 22:22:36', 0);
INSERT INTO `tag_scan` VALUES (309, 1, '180.101.245.247', '江苏省苏州市', '120.61990712', '31.31798737', '2023-03-22 22:22:36', '2023-03-22 22:22:36', 0);
INSERT INTO `tag_scan` VALUES (310, 20, '218.107.17.34', '广东省广州市', '113.27143134', '23.13533631', '2023-03-23 10:13:43', '2023-03-23 10:13:43', 0);
INSERT INTO `tag_scan` VALUES (311, 20, '218.107.17.34', '广东省广州市', '113.27143134', '23.13533631', '2023-03-23 10:14:02', '2023-03-23 10:14:02', 0);
INSERT INTO `tag_scan` VALUES (312, 20, '59.83.208.108', '山东省济南市', '117.02496707', '36.68278473', '2023-03-23 10:17:02', '2023-03-23 10:17:02', 0);
INSERT INTO `tag_scan` VALUES (313, 1, '59.83.208.104', '山东省济南市', '117.02496707', '36.68278473', '2023-03-23 10:17:03', '2023-03-23 10:17:03', 0);
INSERT INTO `tag_scan` VALUES (314, 1, '180.101.245.248', '江苏省苏州市', '120.61990712', '31.31798737', '2023-03-23 10:17:03', '2023-03-23 10:17:03', 0);
INSERT INTO `tag_scan` VALUES (315, 24, '58.248.179.144', '广东省广州市', '113.27143134', '23.13533631', '2023-03-27 10:27:16', '2023-03-27 10:27:16', 0);
INSERT INTO `tag_scan` VALUES (316, 24, '58.248.179.144', '广东省广州市', '113.27143134', '23.13533631', '2023-03-27 10:27:42', '2023-03-27 10:27:42', 0);
INSERT INTO `tag_scan` VALUES (317, 24, '58.248.179.144', '广东省广州市', '113.27143134', '23.13533631', '2023-03-27 10:28:03', '2023-03-27 10:28:03', 0);
INSERT INTO `tag_scan` VALUES (318, 23, '223.104.76.227', '广东省广州市', '113.27143134', '23.13533631', '2023-03-27 17:36:36', '2023-03-27 17:36:36', 0);
INSERT INTO `tag_scan` VALUES (319, 23, '223.104.76.227', '广东省广州市', '113.27143134', '23.13533631', '2023-03-27 17:36:36', '2023-03-27 17:36:36', 0);
INSERT INTO `tag_scan` VALUES (320, 25, '223.104.76.227', '广东省广州市', '113.27143134', '23.13533631', '2023-03-27 17:37:46', '2023-03-27 17:37:46', 0);
INSERT INTO `tag_scan` VALUES (321, 24, '58.248.179.144', '广东省广州市', '113.27143134', '23.13533631', '2023-03-27 17:39:25', '2023-03-27 17:39:25', 0);
INSERT INTO `tag_scan` VALUES (322, 24, '58.248.179.144', '广东省广州市', '113.27143134', '23.13533631', '2023-03-27 17:39:29', '2023-03-27 17:39:29', 0);
INSERT INTO `tag_scan` VALUES (323, 25, '58.248.179.144', '广东省广州市', '113.27143134', '23.13533631', '2023-03-27 17:45:10', '2023-03-27 17:45:10', 0);
INSERT INTO `tag_scan` VALUES (324, 25, '112.97.56.133', '广东省深圳市', '114.06455184', '22.54845664', '2023-04-04 15:49:58', '2023-04-04 15:49:58', 0);
INSERT INTO `tag_scan` VALUES (325, 22, '124.42.146.75', '广东省深圳市', '114.06455184', '22.54845664', '2023-04-05 03:18:52', '2023-04-05 03:18:52', 0);
INSERT INTO `tag_scan` VALUES (326, 22, '127.0.0.1', '本地测试', '*', '*', '2023-04-05 04:18:55', '2023-04-05 04:18:55', 0);

-- ----------------------------
-- Table structure for template_phase
-- ----------------------------
DROP TABLE IF EXISTS `template_phase`;
CREATE TABLE `template_phase`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '环节模板ID',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '企业ID',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '模板名称',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '模板内容（JSON格式）',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `deleted` int(1) NULL DEFAULT 0 COMMENT '逻辑删除：0未删除、1已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of template_phase
-- ----------------------------
INSERT INTO `template_phase` VALUES (1, 1, '取证', '[{\"title\":\"取证人\",\"type\":\"text\"},{\"title\":\"取证时间\",\"type\":\"text\"},{\"title\":\"取证地点\",\"type\":\"text\"},{\"title\":\"取证图片\",\"type\":\"image\"},{\"title\":\"取证视频\",\"type\":\"video\"}]', '2023-01-14 14:32:42', '2023-01-15 23:37:53', 0);
INSERT INTO `template_phase` VALUES (2, 1, '走访', '[{\"title\":\"走访人\",\"type\":\"text\"},{\"title\":\"走访时间\",\"type\":\"text\"},{\"title\":\"走访地点\",\"type\":\"text\"},{\"title\":\"走访录音\",\"type\":\"audio\"}]', '2023-01-14 14:36:30', '2023-01-15 23:37:54', 0);
INSERT INTO `template_phase` VALUES (3, 1, '结案', '[{\"title\":\"结案人\",\"type\":\"text\"},{\"title\":\"结案时间\",\"type\":\"text\"},{\"title\":\"结案地点\",\"type\":\"text\"},{\"title\":\"结案文件\",\"type\":\"file\"}]', '2023-01-14 14:38:52', '2023-01-15 23:37:55', 0);
INSERT INTO `template_phase` VALUES (4, 1, '新增环节', '[{\"title\":\"新增环节1\",\"type\":\"text\",\"value\":\"这是新增环节1\"},{\"title\":\"环节2\",\"type\":\"file\",\"value\":\"QmetdxbPhznkxZe4ybhkU91eGtRFs2KCRNz1Vt8uWiR6Sr\"}]', '2023-01-15 21:09:13', '2023-03-16 10:33:38', 0);
INSERT INTO `template_phase` VALUES (5, 1, '调查', '[{\"title\":\"现场调查\",\"type\":\"text\",\"value\":\"调查事件缘由。\"}]', '2023-03-21 17:02:06', '2023-03-21 17:02:06', 0);
INSERT INTO `template_phase` VALUES (6, 1, '1', NULL, '2023-03-24 11:22:54', '2023-03-24 11:22:54', 0);

-- ----------------------------
-- Table structure for template_prop
-- ----------------------------
DROP TABLE IF EXISTS `template_prop`;
CREATE TABLE `template_prop`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '属性模板ID',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '企业ID',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '属性名称',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '属性内容（JSON格式）',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `deleted` int(1) NULL DEFAULT 0 COMMENT '逻辑删除：0未删除、1已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of template_prop
-- ----------------------------
INSERT INTO `template_prop` VALUES (1, 1, '行政', '[{\"title\":\"拍摄时间\",\"type\":\"text\"},{\"title\":\"拍摄地点\",\"type\":\"text\"},{\"title\":\"主体关系\",\"type\":\"text\"}]', '2023-01-14 14:32:42', '2023-01-15 23:37:48', 0);
INSERT INTO `template_prop` VALUES (2, 1, '刑事', '[{\"title\":\"拍摄时间\",\"type\":\"text\"},{\"title\":\"拍摄地点\",\"type\":\"text\"},{\"title\":\"主体关系\",\"type\":\"text\"}]', '2023-01-14 14:36:30', '2023-01-15 23:37:49', 0);
INSERT INTO `template_prop` VALUES (3, 1, '民事', '[]', '2023-01-14 14:38:52', '2023-03-22 17:02:25', 0);
INSERT INTO `template_prop` VALUES (4, 1, '天气', '[{\"title\":\"温度\",\"type\":\"text\",\"value\":\"38\"},{\"title\":\"湿度\",\"type\":\"text\",\"value\":\"77%\"}]', '2023-03-11 10:07:59', '2023-03-14 11:32:50', 0);
INSERT INTO `template_prop` VALUES (5, 1, '天气', '[{\"title\":\"温度\",\"type\":\"text\",\"value\":\"38\"},{\"title\":\"湿度\",\"type\":\"text\",\"value\":\"77%\"}]', '2023-03-14 11:34:57', '2023-03-14 11:35:53', 1);
INSERT INTO `template_prop` VALUES (6, 1, '测试模板0314', '[{\"title\":\"属性1\",\"type\":\"text\",\"value\":\"这是测试模板属性1\"},{\"title\":\"属性2\",\"type\":\"image\",\"value\":\"QmUqQWS6xM2JvaJyxmxuV5uNbqWfqkLU6UjrwezGpNtLiK\"}]', '2023-03-14 16:56:16', '2023-03-16 10:32:06', 0);
INSERT INTO `template_prop` VALUES (7, 1, '刑事模板2', '[{\"title\":\"拍摄时间\",\"type\":\"text\"},{\"title\":\"拍摄地点\",\"type\":\"text\"},{\"title\":\"主体关系\",\"type\":\"text\"},{\"title\":\"新属性\",\"type\":\"text\",\"value\":\"这是新属性\"}]', '2023-03-16 17:34:05', '2023-03-16 17:34:05', 0);
INSERT INTO `template_prop` VALUES (8, 1, '民事纠纷', '[{\"title\":\"碰瓷\",\"type\":\"image\",\"value\":\"QmWjE85QiJvK8zYvGzD1hPJhQ2kmkGJuMLm33NpDrmMwkA\"},{\"title\":\"花瓶打碎了\",\"type\":\"text\",\"value\":\"王某不小心把某商场的花瓶打碎了，商场要求王某大额赔偿。\"}]', '2023-03-21 16:59:48', '2023-03-24 10:53:31', 0);

-- ----------------------------
-- Table structure for video
-- ----------------------------
DROP TABLE IF EXISTS `video`;
CREATE TABLE `video`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '视频ID',
  `company_id` bigint(20) NULL DEFAULT NULL COMMENT '企业ID',
  `cid` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '视频CID',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT 'user' COMMENT '视频名称',
  `description` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '视频描述',
  `only_first` bit(1) NULL DEFAULT b'0' COMMENT '仅首次扫码可见',
  `status` bit(1) NULL DEFAULT b'1' COMMENT '批次状态：false禁用、true启用',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `deleted` int(1) NULL DEFAULT 0 COMMENT '逻辑删除：0未删除、1已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10015 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of video
-- ----------------------------
INSERT INTO `video` VALUES (10000, 1, 'QmQq3wi5rRFfvqQkExSCrChduggwtWnGJDWW2pC21Nvktz', '杀人了', '快跑啊', b'0', b'1', '2023-01-15 17:22:04', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10001, 1, 'QmVXM7EHabfohAtotLYW8cSbFCTmXxhqVffzVFY8hTTvMm', '测试-test', '广州世安智慧1', b'0', b'1', '2023-02-14 17:53:55', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10002, 1, 'QmVXM7EHabfohAtotLYW8cSbFCTmXxhqVffzVFY8hTTvMm', 'test', '3123', b'0', b'1', '2023-02-15 15:39:53', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10003, 1, 'QmQq3wi5rRFfvqQkExSCrChduggwtWnGJDWW2pC21Nvktz', '杀人现场', '可怕', b'0', b'1', '2023-03-11 10:09:24', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10004, 1, 'QmQq3wi5rRFfvqQkExSCrChduggwtWnGJDWW2pC21Nvktz', '测试0314', '平平无奇的测试', b'0', b'1', '2023-03-14 16:32:41', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10005, 1, 'QmbbevyGmvHh1MYCiLCkC52zF4yskCwm34snDtjs7XYzPj', '黑猫喵喵喵', '暨南大学番禺校区的小黑猫', b'0', b'1', '2023-03-14 22:21:57', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10006, 1, 'QmVbv644mYWWap3bXEVtPqW5WhCz3fapEpgCcGNNwitSZX', '暨大偶遇苏神', 'SUUUUUUUUUUUUUUUU！！！', b'0', b'1', '2023-03-14 22:51:28', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10007, 1, 'Qmc1NR5Yr1gShytr3BhKHR9bo2wp4vDEkuarEgX1ahNYFS', '视频0316', '这是视频0316', b'0', b'1', '2023-03-16 10:39:17', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10008, 1, 'QmReNXBG7sYrF2tzy7azURiqEDuV8LZUFx1MkoC7JiEy2j', '测试', '测试添加视频', b'0', b'1', '2023-03-22 15:10:04', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10009, 1, 'QmUhLpPwqW7Qjy2ZJRorXtKmvEZqWisJ8WBVhBipZqAXBk', '123', '123', b'0', b'1', '2023-03-23 17:01:16', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10010, 1, 'QmcsG2TwSS7foSkwrLD9YEUoePxoAuU4cvXfEHM2dRN1Ee', '视频格式', '视频格式', b'0', b'1', '2023-03-24 10:57:30', '2023-04-05 04:47:53', 1);
INSERT INTO `video` VALUES (10011, 1, 'QmXqazajhfodpzuEbQ1aJTRuBqfstonyaTMi2xjxQCYQ2s', '测试视频格式', '测试视频格式', b'0', b'1', '2023-03-24 11:25:09', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10012, 1, 'QmQq3wi5rRFfvqQkExSCrChduggwtWnGJDWW2pC21Nvktz', 'test', 'test', b'0', b'1', '2023-03-25 22:26:59', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10013, 1, 'QmQq3wi5rRFfvqQkExSCrChduggwtWnGJDWW2pC21Nvktz', 'xrl', 'hello worldhello worldhello world', b'0', b'1', '2023-04-05 01:43:27', '2023-04-05 04:47:53', 0);
INSERT INTO `video` VALUES (10014, 1, 'QmQq3wi5rRFfvqQkExSCrChduggwtWnGJDWW2pC21Nvktz', 'roroishere', 'hello world hello world hello world', b'0', b'1', '2023-04-05 01:49:31', '2023-04-05 04:47:53', 0);

-- ----------------------------
-- Table structure for video_phase
-- ----------------------------
DROP TABLE IF EXISTS `video_phase`;
CREATE TABLE `video_phase`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '视频环节ID（一个视频多份环节）',
  `video_id` bigint(20) NULL DEFAULT NULL COMMENT '视频ID',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '环节名称',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '环节内容（JSON格式）',
  `tx_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '存证ID',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `deleted` int(1) NULL DEFAULT 0 COMMENT '逻辑删除：0未删除、1已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 49 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of video_phase
-- ----------------------------
INSERT INTO `video_phase` VALUES (1, 10000, '取证', '[{\"title\":\"取证人\",\"type\":\"text\",\"value\":\"李明\"},{\"title\":\"取证时间\",\"type\":\"text\",\"value\":\"2021-03-14\"},{\"title\":\"取证地点\",\"type\":\"text\",\"value\":\"上海\"},{\"title\":\"取证图片\",\"type\":\"image\",\"value\":\"QmVQbeeSAWCi4SZ2et3D39ynaJ7G1tUhG2hqs7mDAk34gy\"},{\"title\":\"取证视频\",\"type\":\"video\",\"value\":\"QmQq3wi5rRFfvqQkExSCrChduggwtWnGJDWW2pC21Nvktz\"}]', '0x9022fe8395b54fd6b5511a179304a7486a7dcb4bdf8c162a4ae01a9014289873', '2023-01-15 17:37:47', '2023-01-15 23:54:54', 0);
INSERT INTO `video_phase` VALUES (2, 10001, '新增环节', NULL, '0xf3d546df2ca5dd72786b09943a56f4c97b148a67c328a8f2244f5e0dd23e4676', '2023-02-14 18:20:28', '2023-02-14 18:20:28', 0);
INSERT INTO `video_phase` VALUES (3, 10002, '新增环节', NULL, NULL, '2023-02-21 09:24:17', '2023-02-21 09:24:35', 1);
INSERT INTO `video_phase` VALUES (4, 10002, '新增环节1', '[{\"title\":\"111\",\"type\":\"image\",\"value\":\"QmUKLnW6vnsTdtqez9V2LnNk73qCNnFB3sgsqx9G9um9LA\"}]', NULL, '2023-02-21 09:30:21', '2023-02-23 10:40:09', 1);
INSERT INTO `video_phase` VALUES (5, 10002, '结案', '[{\"title\":\"结案人\",\"type\":\"text\",\"value\":\"李达康\"},{\"title\":\"结案时间\",\"type\":\"text\",\"value\":\"2020-11-11\"},{\"title\":\"结案地点\",\"type\":\"text\",\"value\":\"北京\"},{\"title\":\"结案文件\",\"type\":\"file\",\"value\":\"QmeA7FCpkSx4hKoKEkU49B3i5uCRAjyLPYqEzvCTLvB9Wg\"}]', '0x0bc523ed750cfadaff1f043a6837a252539a3fbf7fdd2542c7ced911fcd4ea68', '2023-02-23 10:44:08', '2023-02-23 10:46:32', 0);
INSERT INTO `video_phase` VALUES (6, 10003, '取证', '[{\"title\":\"取证人\",\"type\":\"text\",\"value\":\"123\"},{\"title\":\"取证时间\",\"type\":\"text\",\"value\":\"123\"},{\"title\":\"取证地点\",\"type\":\"text\",\"value\":\"123\"},{\"title\":\"取证图片\",\"type\":\"image\"},{\"title\":\"取证视频\",\"type\":\"video\"}]', '0xc4c1b6c738b917bbbedd2f8696ee6c61b28d873239031b09645f668cd07840cb', '2023-03-11 10:11:20', '2023-03-11 10:11:33', 0);
INSERT INTO `video_phase` VALUES (7, 10003, '走访', '[{\"title\":\"走访人\",\"type\":\"text\",\"value\":\"222\"},{\"title\":\"走访时间\",\"type\":\"text\",\"value\":\"22\"},{\"title\":\"走访地点\",\"type\":\"text\",\"value\":\"222\"},{\"title\":\"走访录音\",\"type\":\"audio\"}]', '0xabdd38fd443bd840d94da2bff385455d0e34310022096bd6473ee81d3462897d', '2023-03-11 10:11:36', '2023-03-11 10:11:44', 0);
INSERT INTO `video_phase` VALUES (8, 10004, '环节测试0314', '[{\"title\":\"环节测试0314环节1\",\"type\":\"text\",\"value\":\"这是环节测试0314环节1\"},{\"title\":\"环节测试0314环节2\",\"type\":\"image\",\"value\":\"QmTbwRMSgoqi1kGS9grd46xd1FeBWAkhqaPtJeh7ppegLZ\"},{\"title\":\"环节测试0314环节3\",\"type\":\"file\"}]', '0x2e5140c73eaa37dc5444a5e58a00e50a1473c9af8c6bc78941e4bf331dcdb31e', '2023-03-14 17:01:30', '2023-03-14 17:03:15', 0);
INSERT INTO `video_phase` VALUES (9, 10004, '环节测试0314-2', '[{\"title\":\"环节测试0314-2环节1\",\"type\":\"text\",\"value\":\"这是环节测试0314-2环节1\"}]', '0x6f797bc48c0090af55a490147f8edc690d4c8ba697177cf3a61dc1880e592b84', '2023-03-14 17:03:15', '2023-03-14 17:04:36', 0);
INSERT INTO `video_phase` VALUES (10, 10004, '新增环节', NULL, '0x54192ebab7f0103b7b8cf1d0cdfc34d421b55ed5b8bff5f0966d2975269d26c6', '2023-03-14 17:04:36', '2023-03-14 17:04:36', 0);
INSERT INTO `video_phase` VALUES (11, 10004, '环节测试0314-3', '[{\"title\":\"环节测试0314-3环节1\",\"type\":\"image\",\"value\":\"QmTbwRMSgoqi1kGS9grd46xd1FeBWAkhqaPtJeh7ppegLZ\"}]', '0x69ccc74c6b8889b901b31206a16a4af25038fdc4efb96dc956ea494c75994571', '2023-03-14 17:04:45', '2023-03-14 17:05:33', 0);
INSERT INTO `video_phase` VALUES (12, 10004, '新增环节', NULL, NULL, '2023-03-14 17:05:07', '2023-03-14 17:05:33', 1);
INSERT INTO `video_phase` VALUES (13, 10005, '新增环节', '[{\"title\":\"论文\",\"type\":\"file\",\"value\":\"QmaoTSN99hpRg4R1pao2ZgH9pZM63QmMFpk3zLD1gfMxDr\"}]', '0x6a85359320210c101fcd1fbb987e0eebb13601ed72c48912fe05d798c722d150', '2023-03-14 22:40:51', '2023-03-14 22:50:58', 0);
INSERT INTO `video_phase` VALUES (14, 10007, '新增环节', NULL, '0x60f25f4a4421f88a5567398a06fff756cd5bb2a7472585a1fbd729f3f4202e13', '2023-03-16 10:39:48', '2023-03-16 10:39:48', 0);
INSERT INTO `video_phase` VALUES (15, 10007, '新增环节', NULL, '0x95710d73fc81d381eb9bcc7a6dde45b9d278d0ae9650d5fe65dfb2fd998f25d3', '2023-03-16 10:40:02', '2023-03-16 10:40:02', 0);
INSERT INTO `video_phase` VALUES (16, 10007, '新增环节', NULL, '0xa9c3ef1e2a96d3fa989fe760e7f2917c4ad29236e1c71d80c2109d6f1b6a56cd', '2023-03-16 10:40:10', '2023-03-16 10:40:10', 0);
INSERT INTO `video_phase` VALUES (17, 10007, '新增环节', NULL, NULL, '2023-03-16 11:20:17', '2023-03-16 11:20:42', 1);
INSERT INTO `video_phase` VALUES (18, 10007, '新增环节', NULL, '0x5f221dcd561ee2bf1a96fc7177961f09f84d97502fd88a1c489390d0a7498542', '2023-03-19 16:39:19', '2023-03-19 16:39:19', 0);
INSERT INTO `video_phase` VALUES (19, 10005, '新增环节', NULL, NULL, '2023-03-22 14:56:33', '2023-03-22 14:56:55', 1);
INSERT INTO `video_phase` VALUES (20, 10000, '新增环节', NULL, NULL, '2023-03-22 14:57:47', '2023-03-22 14:57:53', 1);
INSERT INTO `video_phase` VALUES (21, 10003, '调查', '[{\"title\":\"现场调查\",\"type\":\"text\",\"value\":\"调查事件缘由。\"}]', '0x07d679966dda890741d3475c9406f012ff79061fc2bede230527ad7321b4def4', '2023-03-22 15:01:38', '2023-03-22 15:04:52', 0);
INSERT INTO `video_phase` VALUES (22, 10008, '调查', '[{\"title\":\"现场调查\",\"type\":\"text\",\"value\":\"调查事件缘由。\"}]', '0xe7680ff22162d3d9be0968c52855577a9f846768b1cd0dc08755cf5aba4c6fc9', '2023-03-22 15:11:54', '2023-03-22 15:12:09', 0);
INSERT INTO `video_phase` VALUES (23, 10008, '新增环节', NULL, NULL, '2023-03-23 11:09:44', '2023-03-23 11:09:44', 0);
INSERT INTO `video_phase` VALUES (24, 10008, '新增环节', NULL, NULL, '2023-03-23 15:25:14', '2023-03-23 15:25:14', 0);
INSERT INTO `video_phase` VALUES (25, 10008, '新增环节', NULL, NULL, '2023-03-23 15:25:21', '2023-03-23 15:25:21', 0);
INSERT INTO `video_phase` VALUES (26, 10007, '新增环节', '[{\"title\":\"11\",\"type\":\"file\"}]', NULL, '2023-03-23 17:15:57', '2023-03-23 17:16:04', 0);
INSERT INTO `video_phase` VALUES (27, 10007, '新增环节', NULL, NULL, '2023-03-23 17:18:10', '2023-03-23 17:18:10', 0);
INSERT INTO `video_phase` VALUES (28, 10006, '新增环节', NULL, NULL, '2023-03-24 11:23:19', '2023-03-24 11:23:19', 0);
INSERT INTO `video_phase` VALUES (29, 10005, '调查', '[{\"title\":\"现场调查\",\"type\":\"text\",\"value\":\"调查事件缘由。\"}]', '0xfb7ed24332b50c65c14a83422cd6838cbd3a230ec0025fa088f2ab262e5afdb7', '2023-03-25 22:22:21', '2023-03-25 22:22:27', 0);
INSERT INTO `video_phase` VALUES (30, 10005, '新增环节', NULL, NULL, '2023-03-25 22:22:57', '2023-03-25 22:22:57', 0);
INSERT INTO `video_phase` VALUES (31, 10011, '新增环节', NULL, '0x663f5aada00a9eeca3d0143b1000b099c0d5cbb0266c9b0fa8d70b6a9abe9f7c', '2023-03-25 22:26:03', '2023-03-25 22:26:03', 0);
INSERT INTO `video_phase` VALUES (32, 10011, '新增环节', NULL, NULL, '2023-03-25 22:26:13', '2023-03-25 22:26:13', 0);
INSERT INTO `video_phase` VALUES (33, 10012, '新增环节', NULL, NULL, '2023-03-25 22:29:45', '2023-03-25 22:29:45', 0);
INSERT INTO `video_phase` VALUES (34, 10012, '新增环节', NULL, NULL, '2023-03-26 15:23:08', '2023-03-27 17:17:05', 1);
INSERT INTO `video_phase` VALUES (35, 10012, '新增环节', NULL, '0xded835549752478a151b60b3da71bf3e5ed5c956a83d3910a866ebcff25efd56', '2023-03-27 17:17:18', '2023-03-27 17:17:18', 0);
INSERT INTO `video_phase` VALUES (36, 10012, '新增环节2', NULL, NULL, '2023-03-27 17:17:25', '2023-04-05 02:58:05', 1);
INSERT INTO `video_phase` VALUES (37, 10014, '新增环节', NULL, '0xfc9d952e979d30b0013c2d978460e7828e897f28efe09a3573779f50ae47aeed', '2023-04-05 01:50:27', '2023-04-05 01:50:27', 0);
INSERT INTO `video_phase` VALUES (38, 10014, '结案', '[{\"title\":\"结案人\",\"type\":\"text\"},{\"title\":\"结案时间\",\"type\":\"text\"},{\"title\":\"结案地点\",\"type\":\"text\"},{\"title\":\"结案文件\",\"type\":\"file\"}]', '0xf83ae516c6336419275bf0c110229fa79307809bf4a96d25b813f135792f97e8', '2023-04-05 01:50:37', '2023-04-05 01:50:45', 0);
INSERT INTO `video_phase` VALUES (39, 10014, '新增环节', NULL, '0xb0073acde0a9f0182a77206c3fb45ab0ebfaeb8c6c5c3bf5020928d087332515', '2023-04-05 01:51:29', '2023-04-05 01:51:29', 0);
INSERT INTO `video_phase` VALUES (40, 10014, '新增环节', NULL, '0xe34cf4c960bcfa37c68451bb85035ebd77b7728f3c1f18b200b391f3566485bc', '2023-04-05 02:53:04', '2023-04-05 02:53:04', 0);
INSERT INTO `video_phase` VALUES (41, 10014, '新增环节', NULL, '0x50af0dff67afa4a7774e7d4e62dfbea0767d8e0d0742e2d6ac818fca944598d6', '2023-04-05 02:54:58', '2023-04-05 02:54:58', 0);
INSERT INTO `video_phase` VALUES (42, 10014, '新增环节', NULL, '0xbbcdbe1a1c4aa9d28614773facca12d2de3a18a925bec8c8801ba5fbf9ac2444', '2023-04-05 02:55:18', '2023-04-05 02:55:18', 0);
INSERT INTO `video_phase` VALUES (43, 10014, '新增环节', NULL, '0x945ce89727f99c823e9fdb7bb1d7c26f99932fb31ca981169c2f5038df9aeb20', '2023-04-05 02:55:44', '2023-04-05 02:55:44', 0);
INSERT INTO `video_phase` VALUES (44, 10014, '新增环节', NULL, '0x9faa7671ae9e55ee2c033bcdfe8eebda014317d4ff55f94d8b9d602f437fb4b7', '2023-04-05 03:02:11', '2023-04-05 03:02:18', 0);
INSERT INTO `video_phase` VALUES (45, 10014, '新增环节', NULL, '0x8d5850866e32e99c91ddd94aa2502e00817988ae87dbdf2d4776b6a9e76bf0d6', '2023-04-05 03:03:55', '2023-04-05 03:04:02', 0);
INSERT INTO `video_phase` VALUES (46, 10014, '新增环节', NULL, '0xa99f402a0848b98dc36a5ea221d033f60aa99e8c2e086b9ad4e428ab8f275dce', '2023-04-05 03:04:44', '2023-04-05 03:04:53', 0);
INSERT INTO `video_phase` VALUES (47, 10014, '新增环节', NULL, '0x7688f034d855ee359268ad7818fbfa18457e2827f1387ac7a2caafbe4a5793cf', '2023-04-05 03:05:57', '2023-04-05 03:06:02', 0);
INSERT INTO `video_phase` VALUES (48, 10014, '新增环节', NULL, NULL, '2023-04-05 03:07:40', '2023-04-05 03:07:40', 0);

-- ----------------------------
-- Table structure for video_prop
-- ----------------------------
DROP TABLE IF EXISTS `video_prop`;
CREATE TABLE `video_prop`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '视频属性ID（一个视频一份属性）',
  `video_id` bigint(20) NULL DEFAULT NULL COMMENT '视频ID',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '属性名称',
  `content` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_bin NULL COMMENT '属性内容（JSON格式）',
  `tx_id` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '存证ID',
  `create_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) COMMENT '创建时间',
  `update_time` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0) COMMENT '更新时间',
  `deleted` int(1) NULL DEFAULT 0 COMMENT '逻辑删除：0未删除、1已删除',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 15 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of video_prop
-- ----------------------------
INSERT INTO `video_prop` VALUES (1, 10000, '刑事', '[{\"title\":\"拍摄时间\",\"type\":\"text\",\"value\":\"2021-03-14\"},{\"title\":\"拍摄地点\",\"type\":\"text\",\"value\":\"上海\"},{\"title\":\"主体关系\",\"type\":\"text\",\"value\":\"父亲\"}]', '0x6ea217dc7a02a9e039a6781f63cd5b33a9725433e3d920274914972d6d26537a', '2023-01-15 18:24:13', '2023-01-15 23:54:46', 0);
INSERT INTO `video_prop` VALUES (2, 10001, '行政', '[{\"title\":\"拍摄时间\",\"type\":\"text\"},{\"title\":\"拍摄地点\",\"type\":\"text\"},{\"title\":\"主体关系\",\"type\":\"text\"}]', '0xa5d86083565bb18783291392da1f5de267836415fb268d801e9b132f0fda9030', '2023-02-14 18:20:15', '2023-02-14 18:20:15', 0);
INSERT INTO `video_prop` VALUES (3, 10002, '刑事', '[{\"title\":\"拍摄时间\",\"type\":\"text\",\"value\":\"42342\"},{\"title\":\"拍摄地点\",\"type\":\"text\",\"value\":\"234234\"},{\"title\":\"主体关系\",\"type\":\"text\",\"value\":\"24242\"}]', '0xde5aae7d78e9b2f1f852f114cf413a786d01994ed0c268fb64df0cf72e320e91', '2023-02-15 15:44:29', '2023-02-15 15:44:29', 0);
INSERT INTO `video_prop` VALUES (4, 10003, '天气111', '[{\"title\":\"温度\",\"type\":\"text\",\"value\":\"38\"}]', '0x0f65c3830baaa6d9df7ddb72b1fe60b416211d692ca7d5b7e7fa57196d87f771', '2023-03-11 10:10:15', '2023-03-11 10:10:15', 0);
INSERT INTO `video_prop` VALUES (5, 10004, '测试模板0314', NULL, '0xe70a289cc64abf61cda1b2c6eaf6df8ebccc3bb4a4a1024271f359bcc80f5c1b', '2023-03-14 16:53:19', '2023-03-14 16:53:19', 0);
INSERT INTO `video_prop` VALUES (6, 10005, '天气', '[{\"title\":\"温度\",\"type\":\"text\",\"value\":\"38\"},{\"title\":\"湿度\",\"type\":\"text\",\"value\":\"77%\"}]', '0xed5d450e1f2b33fe83f421e89a64cabc24166718a02bbedfb2e920dbca31bdfb', '2023-03-15 22:32:57', '2023-03-15 22:32:57', 0);
INSERT INTO `video_prop` VALUES (7, 10006, '模板0316', NULL, '0x4a5bd5dfaf97d6f18ef431d343ef756d9d85abe9710a4e3f550463cd4811a716', '2023-03-16 10:35:07', '2023-03-16 10:35:07', 0);
INSERT INTO `video_prop` VALUES (8, 10007, '刑事', '[{\"title\":\"拍摄时间\",\"type\":\"text\"},{\"title\":\"拍摄地点\",\"type\":\"text\"},{\"title\":\"主体关系\",\"type\":\"text\"}]', '0x9b76ba2a318785be4169169bcce9d43c24b8079fdacb3f8805ff179049682eee', '2023-03-16 10:39:40', '2023-03-16 10:39:40', 0);
INSERT INTO `video_prop` VALUES (9, 10008, '民事纠纷', '[{\"title\":\"碰瓷\",\"type\":\"image\",\"value\":\"QmWjE85QiJvK8zYvGzD1hPJhQ2kmkGJuMLm33NpDrmMwkA\"}]', '0x4e8690c16219d616e0da264b7bc00c05d91162b9a8e86a2b334875e2667992a8', '2023-03-22 15:11:33', '2023-03-22 15:11:33', 0);
INSERT INTO `video_prop` VALUES (10, 10009, '行政', '[{\"title\":\"拍摄时间\",\"type\":\"text\",\"value\":\"2022-1-1\"},{\"title\":\"拍摄地点\",\"type\":\"text\",\"value\":\"广州\"},{\"title\":\"主体关系\",\"type\":\"text\",\"value\":\"主播\"}]', '0x69e6de588a3e1a69ad67196a13e06ba3e1dcdb35c786709efe51f9338bf742df', '2023-03-23 17:02:57', '2023-03-23 17:02:57', 0);
INSERT INTO `video_prop` VALUES (11, 10011, '天气', '[{\"title\":\"温度\",\"type\":\"text\",\"value\":\"38\"},{\"title\":\"湿度\",\"type\":\"text\",\"value\":\"77%\"}]', '0x3a21eae88da1b7c5b5b50a5a3c327e2ecf3671f2b036b302e9276cfdc9f0cc09', '2023-03-25 22:23:45', '2023-03-25 22:23:45', 0);
INSERT INTO `video_prop` VALUES (12, 10012, '测试模板0314', '[{\"title\":\"属性1\",\"type\":\"text\",\"value\":\"这是测试模板属性1\"},{\"title\":\"属性2\",\"type\":\"image\",\"value\":\"QmUqQWS6xM2JvaJyxmxuV5uNbqWfqkLU6UjrwezGpNtLiK\"}]', '0x39b7610eb8d8a6a72a8a004c20516cc77fbed6968b168a9f7d473ecf397164bb', '2023-03-25 22:27:11', '2023-03-25 22:27:11', 0);
INSERT INTO `video_prop` VALUES (13, 10013, '天气', '[{\"title\":\"温度\",\"type\":\"text\",\"value\":\"38\"},{\"title\":\"湿度\",\"type\":\"text\",\"value\":\"77%\"}]', '0x6bad974ade0f86329b98ffe7649d60ff5c559088f81121f23a2d22dfee966dad', '2023-04-05 01:43:35', '2023-04-05 01:43:35', 0);
INSERT INTO `video_prop` VALUES (14, 10014, '行政', '[{\"title\":\"拍摄时间\",\"type\":\"text\"},{\"title\":\"拍摄地点\",\"type\":\"text\"},{\"title\":\"主体关系\",\"type\":\"text\"}]', '0x22116337660368534c236bbb0eecca340582bbcfbb9d5774a07d352026948396', '2023-04-05 01:49:39', '2023-04-05 01:49:39', 0);

SET FOREIGN_KEY_CHECKS = 1;
