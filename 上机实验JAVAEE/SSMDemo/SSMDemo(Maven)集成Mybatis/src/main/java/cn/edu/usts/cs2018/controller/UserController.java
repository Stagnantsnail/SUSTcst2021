package cn.edu.usts.cs2018.controller;

import java.io.IOException;
import java.util.List;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import cn.edu.usts.cs2018.entity.User;
import cn.edu.usts.cs2018.service.base.IUserService;
import cn.edu.usts.cs2018.utils.Pagination;
import org.apache.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

/**
 * @program: Spring MVC控制器类
 * @description: User表的CRUD示例.
 * @author: Mr.Lu, DCE, USTS.
 * @create: 2020-04-13 12:55
 **/

//  wepapps/ssm/common/userController/login
// http://192.168.0.123:8080/ssm/
//	http://192.168.0.123:8080/userController/login

//   <form action="userController/login" method="post">

	//</form>
//

@Controller(value = "userController")
@RequestMapping("/userController")
public class UserController {
	// Service对象，属性注入。
	@Autowired
	@Qualifier("userService")
//	@Resource(name="userService")
	private IUserService userService;

	public void setUserService(IUserService userService) {
		this.userService = userService;
	}

	//在需要使用日志的地方加上这句代码即可,如果使用AOP，怎么实现？
	private static Logger logger = Logger.getLogger(UserController.class);

	@RequestMapping(value="/login",method = RequestMethod.POST)
	public String login(User user , HttpServletRequest resquest, HttpServletResponse response) {
		User u = userService.login(user);	// user自动绑定，并存储在RequestContext, 属性为"user"
		String resultView = "Failure" ;
		if( u != null) {
			logger.info(u);
			HttpSession session = resquest.getSession();
			session.removeAttribute("User");
			session.setAttribute("User", u);		// 用户登录成功的信息写入Session中。新加入属性：User，值为:u
            session.setAttribute("user", u);		// 用户登录成功的信息写入Session中。新加入属性：user，值为:u
			resultView = "Success";
		}

		logger.info(resultView);
		return  resultView;
	}
	// 可以是AJAX，返回JSON数据
	@RequestMapping(value="/update", produces={"text/html;charset=UTF-8;","application/json;"})
	@ResponseBody
	public String update(User user ) {
		int i = userService.update(user);
		String result = "{\"success\":false,\"msg\":\"修改失败。\"}";
		if( i >= 1) {
			System.out.println(user);
			result = "{\"success\":true,\"msg\":\"修改成功。\"}";
		}

		logger.info(result);
		return  result;
	}

	@RequestMapping(value="/logout",method = RequestMethod.GET)
    public String logout(HttpServletRequest resquest) {
        String resultView = "Goodby";

        HttpSession session = resquest.getSession();
        session.removeAttribute("User");
        session.invalidate();		// 销毁Session中。
		logger.info("logout");
        return  resultView;
    }

	/**
	 * 对于ajax请求，返回请求结果，解决中文乱码问题。
	 * @param out
	 * @param response
	 */
	protected void writeJSON2Response(Object out, HttpServletResponse response) {
		response.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        try {
			response.getWriter().print(out);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
	
	//=================User表的CRUD示例===============
	/**
	 * 解决ajax请求中的中文乱码问题
	 * 功能：查询获取所有用户(ajax方式的请求，返回JSON数据)
	 * 数据绑定：绑定简单数据类型
     * @param page   指定页，缺省1
     * @param rows   每页大小，缺省10
	 * @param response  返回的响应
	 */
//	@RequestMapping(value="/getUsers")
	@RequestMapping(value="/getUsers", produces={"text/html;charset=UTF-8;","application/json;"})
	@ResponseBody
	public String  getAllUser(@RequestParam(value="page",defaultValue="1")Integer page,
						@RequestParam(value="rows",defaultValue="10")Integer rows, HttpServletResponse response) {
		//select * from users limit $offset,$rows
		long size = userService.count(null);

		Pagination pager = userService.getPagination(page, rows);
		String strResult = null;
		if (pager != null) {
			strResult = pager.toJSON();
		}
		logger.info(strResult);
        //返回json格式数据
		return  strResult;
    }	
	
	/**
	 * 新增用户(ajax方式的请求，返回JSON数据)
	 * 数据绑定：绑定POJO
	 * @param user
	 * @param response
	 */
	@RequestMapping(value="/addUser")	
	@ResponseBody
	public void addUser(User user , HttpServletResponse response) {
		Object result = "{\"errorMsg\":\"数据保存出错。\"}";
		System.out.println(user);
		if(userService.insert(user) == 1) {
			result = user.toString();
		}
		writeJSON2Response(result, response);
	}
	
	/**
	 * 编辑用户(ajax方式的请求，返回JSON数据)	 
	 * 数据绑定：绑定POJO
	 * @param user
	 * @param response
	 */
	@RequestMapping("/editUser")
	public void editUser(User user , HttpServletResponse response) {
		Object result = "{\"errorMsg\":\"数据更新出错。\"}";
		System.out.println(user);
		
		if(userService.update(user) ==1) {
			result =  user.toString();
		}
		writeJSON2Response(result, response);
	}
	
	/**
	 * 删除用户(ajax方式的请求，返回JSON数据)	 
	 * @param id
	 * @param response
	 */
	@RequestMapping("/deleteUser")
	public void deleteUser(Integer id , HttpServletResponse response) {
		Object result = "{\"errorMsg\":\"数据删除出错。\"}";
		
		if(userService.delete(id) == 1) {
			result = "{\"success\":true}";
		}
		writeJSON2Response(result, response);
	}
	
	//===============User表的CRUD示例结束===============
	
	/**
	 * @param id 查询的id
	 * @return 返回的视图success.jsp
	 */
	@RequestMapping("/selectUser")
	public String selectUser(@RequestParam(value="user_id")Integer id) {
	    System.out.println("id="+id);
	    return "success";
	}

	/**
	 * 向用户注册页面跳转(http://localhost:808/SpringMVCDemo/toRegister)
	 * 转跳至：/WEB-INF/js/register.jsp
	 */
	@RequestMapping("/toRegister")
	public String toRegister( ) {
	    return "register";
	}
	
	/**
	 * 接收用户注册信息
	 */
	@RequestMapping("/registerUser")
	public String registerUser(User user) {
	    String username = user.getUserName();
	    String password = user.getPassword();
	    System.out.println("username="+username);
	    System.out.println("password="+password);
	    return "success";
	}

	/**
	 * 向用户列表页面跳转(http://localhost:808/SpringMVCDemo/toUser)
	 * 转跳至：/WEB-INF/js/user.jsp
	 */
	@RequestMapping("/toUser")
	public String selectUsers( ) {
	    return "user";
	}
	/**
	 * 接收批量删除用户的方法
	 */
	@RequestMapping("/deleteUsers")
	public String deleteUsers(Integer[] ids) {
	    if(ids !=null){
	        for (Integer id : ids) {            
	// 使用输出语句模拟已经删除了用户
	System.out.println("删除了id为"+id+"的用户！");
	        }	
	    }else{
	        System.out.println("ids=null");
	    }
	    return "success";
	}

	/**
	 * 向用户批量修改页面跳转(http://localhost:808/SpringMVCDemo/toUserEdit)
	 * 转跳至：/WEB-INF/js/user_edit.jsp
	 */
	@RequestMapping("/toUserEdit")
	public String toUserEdit() {
	    return "user_edit";
	}
	/**
	 * 接收批量修改用户的方法
	 */
//	@RequestMapping("/editUsers")
//	public String editUsers(UserVO userList) {
//	    // 将所有用户数据封装到集合中
//	    List<User> users = userList.getUsers();
//	    // 循环输出所有用户信息
//	    for (User user : users) {
//	        // 如果接收的用户id不为空，则表示对该用户进行了修改
//	        if(user.getId() !=null){
//	            System.out.println("修改了id为"+user.getId()+
//	                    "的用户名为："+user.getName());
//	        }
//	    }
//	    return "success";
//	}


}
