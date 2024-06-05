import com.github.pagehelper.PageHelper;
import com.goos.Utils.mybatisUtil;
import com.goos.mapper.mapper;
import org.apache.ibatis.session.SqlSession;
import org.junit.Test;

import java.util.List;

public class text {
    @Test
    public void s(){
        SqlSession sqlSession = mybatisUtil.getSqlSession("mybatisConfig.xml");
        mapper mapper = sqlSession.getMapper(mapper.class);
        PageHelper.startPage(1,5);
        List query = mapper.query(null, null);
        System.out.println(query);
    }

}
