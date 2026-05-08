create table if not exists biz_user_punish_log (
  id bigint(20) not null auto_increment,
  user_id bigint(20) not null,
  action varchar(10) not null,
  reason varchar(500) default null,
  ban_end_time datetime default null,
  create_by varchar(64) default '',
  create_time datetime default current_timestamp,
  primary key (id),
  key idx_biz_user_punish_user (user_id),
  key idx_biz_user_punish_action (action)
) engine=innodb default charset=utf8mb4 comment='业务用户封禁/解封记录';

create table if not exists biz_article_review (
  id bigint(20) not null auto_increment,
  article_id bigint(20) not null,
  reviewer varchar(64) default '',
  result varchar(20) not null,
  reason varchar(500) default null,
  hit_level tinyint(1) default null,
  hit_words varchar(2000) default null,
  create_time datetime default current_timestamp,
  primary key (id),
  key idx_biz_article_review_article (article_id),
  key idx_biz_article_review_result (result),
  key idx_biz_article_review_time (create_time)
) engine=innodb default charset=utf8mb4 comment='文章审核记录';

create table if not exists biz_sensitive_word (
  id bigint(20) not null auto_increment,
  word varchar(200) not null,
  category varchar(50) default null,
  level tinyint(1) not null default 1,
  match_type varchar(10) not null default 'exact',
  status tinyint(1) not null default 1,
  create_by varchar(64) default '',
  create_time datetime default current_timestamp,
  update_by varchar(64) default '',
  update_time datetime default current_timestamp on update current_timestamp,
  primary key (id),
  unique key uk_biz_sensitive_word (word, match_type),
  key idx_biz_sensitive_level (level),
  key idx_biz_sensitive_status (status)
) engine=innodb default charset=utf8mb4 comment='敏感词';

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3000, '内容治理', 0, 5, 'biz', null, '', '', 1, 0, 'M', '0', '0', '', 'nested', 'admin', sysdate(), '内容治理目录'
where not exists (select 1 from sys_menu where menu_id = 3000);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3001, '用户管理', 3000, 1, 'user', 'biz/user/index', '', '', 1, 0, 'C', '0', '0', 'biz:user:list', 'user', 'admin', sysdate(), '业务用户管理'
where not exists (select 1 from sys_menu where menu_id = 3001);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3002, '文章管理', 3000, 2, 'article', 'biz/article/index', '', '', 1, 0, 'C', '0', '0', 'biz:article:list', 'documentation', 'admin', sysdate(), '文章管理'
where not exists (select 1 from sys_menu where menu_id = 3002);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3003, '文章审核', 3000, 3, 'articleReview', 'biz/articleReview/index', '', '', 1, 0, 'C', '0', '0', 'biz:article:query', 'check', 'admin', sysdate(), '文章审核'
where not exists (select 1 from sys_menu where menu_id = 3003);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3004, '敏感词管理', 3000, 4, 'sensitive', 'biz/sensitive/index', '', '', 1, 0, 'C', '0', '0', 'biz:sensitive:list', 'dict', 'admin', sysdate(), '敏感词管理'
where not exists (select 1 from sys_menu where menu_id = 3004);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3100, '用户查询', 3001, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'biz:user:query', '#', 'admin', sysdate(), ''
where not exists (select 1 from sys_menu where menu_id = 3100);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3101, '用户封禁', 3001, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'biz:user:ban', '#', 'admin', sysdate(), ''
where not exists (select 1 from sys_menu where menu_id = 3101);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3102, '用户解封', 3001, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'biz:user:unban', '#', 'admin', sysdate(), ''
where not exists (select 1 from sys_menu where menu_id = 3102);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3200, '文章查询', 3002, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'biz:article:query', '#', 'admin', sysdate(), ''
where not exists (select 1 from sys_menu where menu_id = 3200);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3201, '文章审核', 3003, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'biz:article:review', '#', 'admin', sysdate(), ''
where not exists (select 1 from sys_menu where menu_id = 3201);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3202, '文章下架', 3002, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'biz:article:offline', '#', 'admin', sysdate(), ''
where not exists (select 1 from sys_menu where menu_id = 3202);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3300, '敏感词查询', 3004, 1, '', '', '', '', 1, 0, 'F', '0', '0', 'biz:sensitive:query', '#', 'admin', sysdate(), ''
where not exists (select 1 from sys_menu where menu_id = 3300);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3301, '敏感词新增', 3004, 2, '', '', '', '', 1, 0, 'F', '0', '0', 'biz:sensitive:add', '#', 'admin', sysdate(), ''
where not exists (select 1 from sys_menu where menu_id = 3301);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3302, '敏感词修改', 3004, 3, '', '', '', '', 1, 0, 'F', '0', '0', 'biz:sensitive:edit', '#', 'admin', sysdate(), ''
where not exists (select 1 from sys_menu where menu_id = 3302);

insert into sys_menu (menu_id, menu_name, parent_id, order_num, path, component, query, route_name, is_frame, is_cache, menu_type, visible, status, perms, icon, create_by, create_time, remark)
select 3303, '敏感词删除', 3004, 4, '', '', '', '', 1, 0, 'F', '0', '0', 'biz:sensitive:remove', '#', 'admin', sysdate(), ''
where not exists (select 1 from sys_menu where menu_id = 3303);

insert into sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, remark)
select 3, '运营管理员', 'operator', 3, '1', 1, 1, '0', '0', 'admin', sysdate(), '内容治理全权限'
where not exists (select 1 from sys_role where role_id = 3);

insert into sys_role (role_id, role_name, role_key, role_sort, data_scope, menu_check_strictly, dept_check_strictly, status, del_flag, create_by, create_time, remark)
select 4, '审核员', 'reviewer', 4, '1', 1, 1, '0', '0', 'admin', sysdate(), '仅文章审核'
where not exists (select 1 from sys_role where role_id = 4);

insert ignore into sys_role_menu (role_id, menu_id)
select 3 as role_id, m.menu_id
from sys_menu m
where m.menu_id in (3000,3001,3002,3003,3004,3100,3101,3102,3200,3201,3202,3300,3301,3302,3303);

insert ignore into sys_role_menu (role_id, menu_id)
select 4 as role_id, m.menu_id
from sys_menu m
where m.menu_id in (3000,3003,3200,3201);

