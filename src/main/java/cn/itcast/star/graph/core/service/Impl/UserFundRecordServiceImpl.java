package cn.itcast.star.graph.core.service.Impl;

import cn.hutool.db.sql.Wrapper;
import cn.itcast.star.graph.core.mapper.UserFundMapper;
import cn.itcast.star.graph.core.mapper.UserFundRecordMapper;
import cn.itcast.star.graph.core.pojo.UserFund;
import cn.itcast.star.graph.core.pojo.UserFundRecord;
import cn.itcast.star.graph.core.service.UserFundRecordService;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;


@Service
@Transactional
@Slf4j
public class UserFundRecordServiceImpl extends ServiceImpl<UserFundRecordMapper, UserFundRecord> implements UserFundRecordService {

    @Autowired
    UserFundMapper userFundMapper;
    @Autowired
    UserFundRecordMapper userFundRecordMapper;
    @Override
    public void pointsFreeze(Long userId, Integer money) {

        UserFund userFund = getUserFund(userId);
        if (userFund.getScore()>=money){
            userFund.setScore(userFund.getScore()-money);
            userFund.setFreezeScore(userFund.getFreezeScore()+money);
            userFundMapper.updateById(userFund);
            addFundRecord(userFund.getId(), -money, 0);
            addFundRecord(userFund.getId(),money,1);
        }
        else {
            throw new RuntimeException("账号积分不足");
        }

    }

    private void addFundRecord(Long id, int money, int type) {

        UserFundRecord userFundRecord = new UserFundRecord();
        userFundRecord.setCreateTime(LocalDateTime.now());
        userFundRecord.setFundType(money);
        userFundRecord.setFundId(id);
        userFundRecord.setMoney(money);
        userFundRecordMapper.insert(userFundRecord);


    }

    private UserFund getUserFund(Long userId) {
        UserFund userFund = userFundMapper.selectOne(Wrappers.<UserFund>lambdaQuery().eq(UserFund::getUserId, userId));
        //如果userFund不存在就新建
        if (userFund==null){
            userFund = new UserFund();
            userFund.setUserId(userId);
            userFund.setScore(0L);
            userFund.setVersion(1L);
            userFund.setFreezeScore(0L);
            userFundMapper.insert(userFund);

        }

        return userFund;
    }

    @Override
    public void freezeReturn(Long userId, Integer money) {

        UserFund userFund = getUserFund(userId);
        if (userFund.getFreezeScore()>=money){
            userFund.setScore(userFund.getScore()+money);
            userFund.setFreezeScore(userFund.getFreezeScore()-money);
            userFundMapper.updateById(userFund);
            addFundRecord(userFund.getId(), -money, 1);
            addFundRecord(userFund.getId(),money,0);
        }
        else {
            throw new RuntimeException("冻结账号积分不足");
        }
    }

    @Override
    public void pointsDeduction(Long userId, Integer money) {

        UserFund userFund = getUserFund(userId);
        if (userFund.getFreezeScore()>=money){
            userFund.setFreezeScore(userFund.getFreezeScore()-money);
            UserFund allFund = getUserFund(0L);
            allFund.setScore(allFund.getScore()+money);
            userFundMapper.updateById(userFund);
            userFundMapper.updateById(allFund);
            addFundRecord(userFund.getId(), -money, 1);
            addFundRecord(0L,money,0);
        }
        else {
            throw new RuntimeException("冻结账号积分不足");
        }
    }

    @Override
    public void directDeduction(Long userId, Integer money) {
        UserFund userFund = getUserFund(userId);
        if (userFund.getScore()>=money){
            userFund.setScore(userFund.getScore()-money);
            userFundMapper.updateById(userFund);
            UserFund allFund = getUserFund(0L);
            allFund.setScore(allFund.getScore()+money);
            userFundMapper.updateById(allFund);
            addFundRecord(userFund.getId(), -money, 0);
            addFundRecord(userFund.getId(),money,0);
        }
        else {
            throw new RuntimeException("账号积分不足");
        }

    }
}
