# 需求

这个项目是一个老师的学术主页demo，我现在希望把它变成实际的项目，给客户去使用。还需要一个后台管理系统（包括一个后台管理系统的前端（vue3）和后端（springboot）），可以让老师自己去上传和管理自己的学术主页

- 首页管理、更换图片幻灯片、团队风采图片等
- 编辑新闻，上传
- 添加、删除、管理成员
- 添加、删除、管理研发页的科研成果（团队成绩、代表论文、代表专利、代表奖励、合作伙伴）
- 添加、删除、管理项目页的科研项目
- 添加、删除、电子相册页的各个类型照片
- 添加、删除、管理招贤纳士页的招聘要求

# 要求：

- 后台管理系统的前端开发的时候风格按照hemo3的学术风格，目录按照导航的七个导航（首页Homepage、新闻News、成员People、研发R&D、项目Projects、相片Gallery、招贤Recruit），需要一个登录界面
- 后端（springboot）开发的时候，先设计数据库（mysql），把数据库语言写入一个sql文件中，我自己执行。

# 最终要求 

- 学术主页和后端管理系统链接同一个数据库，客户在后端管理平台修改上传的文件之后，学术主页可以跟着变。

# 调试

这个项目是一个老师的学术主页，用户前端（academic），后端（academic-server），后端管理平台（academic-admin）

一共七个页面， 首页Homepage，新闻News，成员People，研发R&D，项目Projects，相片Gallery，招贤Recruit

现在，帮我完成 用户前端（academic），后端（academic-server），后端管理平台（academic-admin）中 成员People页面的开发，用户可以通过后端管理平台自己管理成员，数据库表在academic-server/database.sql。

现在，帮我完成 用户前端（academic），后端（academic-server），后端管理平台（academic-admin）中 研发R&D页面的开发，用户可以通过后端管理平台自己的页面，数据库表在academic-server/database.sql。

现在，帮我完成 用户前端（academic），后端（academic-server），后端管理平台（academic-admin）中 项目Projects页面的开发，用户可以通过后端管理平台自己的项目，数据库表在academic-server/database.sql。

现在，帮我完成 用户前端（academic），后端（academic-server），后端管理平台（academic-admin）中 项目相片Gallery的开发，用户可以通过后端管理平台自己的电子相册，数据库表在academic-server/database.sql。

现在，帮我完成 用户前端（academic），后端（academic-server），后端管理平台（academic-admin）中 项目相片Gallery的开发，用户可以通过后端管理平台自己的电子相册，数据库表在academic-server/database.sql。

# 调试

这个项目是一个老师的学术主页，用户前端（academic），后端（academic-server），后端管理平台（academic-admin）

一共七个页面， 首页Homepage，新闻News，成员People，研发R&D，项目Projects，相片Gallery，招贤Recruit

现在，帮我完成 用户前端（academic）（先浏览前端，最好不要进行变动，把静态数据变成API调用），后端（academic-server），后端管理平台（academic-admin）中 项目招贤Recruit页面的开发，用户可以通过后端管理平台自己的招聘要求等信息，数据库表在academic-server/database.sql。

现在，帮我完成 用户前端（academic）（先浏览前端，最好不要进行变动，把静态数据变成API调用），后端（academic-server），后端管理平台（academic-admin）中 首页Homepage页面的开发，用户可以通过后端管理平台自己更换删增加幻灯片图片等，数据库表在academic-server/database.sql。



研究中的 阶段成就 和 代表奖励 隐藏掉，先不展示了
academic-admin 也隐藏掉，不再展示tab按钮

members 新增 入学年份、专业、毕业去向 （在update_member_detail.sql中写sql语句修改表结构） 字段修改两个前端，一个后端（增加相应的接口）
