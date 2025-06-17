package com.seg.callMaterial.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.util.StrUtil;
import cn.hutool.poi.excel.ExcelReader;
import cn.hutool.poi.excel.ExcelUtil;
import cn.hutool.poi.excel.ExcelWriter;

import com.baomidou.dynamic.datasource.annotation.DS;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.seg.callMaterial.entity.MaterialUserDO;
import com.seg.exception.ServiceException;
import com.seg.callMaterial.handler.MaterialUserHandler;
import com.seg.callMaterial.mapper.MaterialUserMapper;
import com.seg.callMaterial.model.dto.IPageNumDTO;
import com.seg.callMaterial.model.dto.MaterialUserDTO;
import com.seg.callMaterial.model.dto.MaterialUserSearchDTO;
import com.seg.model.response.Result;
import com.seg.callMaterial.model.vo.MaterialUserVO;
import com.seg.callMaterial.service.MaterialUserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.util.*;
import java.util.stream.Collectors;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author Liu Nanqi
 * @since 2024-04-10
 */
@Service
@DS("callMaterialServer")
public class MaterialUserServiceImpl extends ServiceImpl<MaterialUserMapper, MaterialUserDO> implements MaterialUserService {

    @Resource
    private MaterialUserMapper materialUserMapper;

    /**
     * 查询一个
     */
    @Override
    public MaterialUserVO findOne(MaterialUserSearchDTO searchDTO) {
        LambdaQueryWrapper<MaterialUserDO> qw = getQueryWrapper(searchDTO);
        MaterialUserDO materialUserDO = materialUserMapper.selectOne(qw);
        //转VO
        //这里添加属性
        return MaterialUserHandler.copy2MaterialUserVO(materialUserDO);
    }

    /**
     * 查询清单
     */
    @Override
    public List<MaterialUserVO> findList(MaterialUserSearchDTO searchDTO) {
        LambdaQueryWrapper<MaterialUserDO> qw = getQueryWrapper(searchDTO);
        List<MaterialUserDO> materialUserDOList = materialUserMapper.selectList(qw);
        //转VO
        //这里添加属性
        return MaterialUserHandler.copyList2MaterialUserVO(materialUserDOList);
    }


    /**
     * 查询分页
     */
    @Override
    public IPage<MaterialUserVO> findPage(IPageNumDTO iPageNumDTO, MaterialUserSearchDTO searchDTO) {
        Page<MaterialUserDO> page = new Page<>(iPageNumDTO.getPageNum(), iPageNumDTO.getPageSize());
        LambdaQueryWrapper<MaterialUserDO> qw = getQueryWrapper(searchDTO);
        IPage<MaterialUserDO> iPageMaterialUserDO = this.page(page, qw);
        return iPageMaterialUserDO.convert(MaterialUserHandler::copy2MaterialUserVO);
    }


    /**
     * 批量新增或者更新
     */
    @Override
    public boolean saveOrUpdateList(List<MaterialUserDTO> materialUserDTOList) {
        List<MaterialUserDO> materialUserDOList = BeanUtil.copyToList(materialUserDTOList, MaterialUserDO.class);
        materialUserDOList.forEach(i -> {
            /*更新*/
            if (!StrUtil.isBlankIfStr(i.getId())) {
                i.setCreateTime(null);
                i.setUpdateTime(new Date());
                /*新建*/
            } else {
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            }
        });
        return this.saveOrUpdateBatch(materialUserDOList);
    }


    /**
     * 根据ids，删除
     */
    @Override
    public boolean deleteByID(List<String> ids) {
        return this.removeBatchByIds(ids);
    }


    /**
     * Excel导入,mode:insert(新增),covering(覆盖)
     */
    @Override
    @Transactional(rollbackFor = Exception.class)
    public boolean importExcel(MultipartFile file, String mode) throws IOException {
        InputStream inputStream = file.getInputStream();
        ExcelReader reader = ExcelUtil.getReader(inputStream);
        // 通过 javabean的方式读取Excel内的对象，但是要求表头必须是英文，跟javabean的属性要对应起来
        List<MaterialUserDO> materialUserDOList = reader.readAll(MaterialUserDO.class);

        /*新增*/
        if (StrUtil.similar(mode, "insert") == 1) {
            materialUserDOList = materialUserDOList.stream()
                    .filter(i -> StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            materialUserDOList.forEach(i -> {
                i.setCreateTime(new Date());
                i.setUpdateTime(new Date());
            });
            if (materialUserDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "新增的数据为空");
            } else {
                return this.saveOrUpdateBatch(materialUserDOList);
            }

            /*覆盖*/
        } else if (StrUtil.similar(mode, "covering") == 1) {
            materialUserDOList = materialUserDOList.stream()
                    .filter(i -> !StrUtil.isEmpty(i.getId()))
                    .collect(Collectors.toList());
            materialUserDOList.forEach(i -> {
                i.setUpdateTime(new Date());                              //修改时间
            });
            if (materialUserDOList.isEmpty()) {
                throw new ServiceException(Result.Status.ERROR_CUSTOM, "覆盖数据为空");
            } else {
                return this.saveOrUpdateBatch(materialUserDOList);
            }
        } else {
            throw new ServiceException(Result.Status.ERROR_CUSTOM, "模式错误");
        }
    }


    /**
     * Excel导出
     * WEB使用:
     * window.open("http://localhost:5050/callMaterial/materialUser/exportExcel")
     */
    @Override
    public void exportExcel(HttpServletResponse response) throws Exception {

        // 从数据库查询出所有的数据
        List<MaterialUserDO> list = this.list();
        // 通过工具类创建writer 写出到磁盘路径
//        ExcelWriter writer = ExcelUtil.getWriter(filesUploadPath + "/MaterialUser信息.xlsx");
        // 在内存操作，写出到浏览器
        ExcelWriter writer = ExcelUtil.getWriter(true);

        //自定义标题别名
        writer.addHeaderAlias("id", "id");
        writer.addHeaderAlias("userName", "用户登录名");
        writer.addHeaderAlias("userId", "用户工号");
        writer.addHeaderAlias("userFullName", "用户姓名");
        writer.addHeaderAlias("email", "电子邮箱");
        writer.addHeaderAlias("phoneNumber", "联系电话");
        writer.addHeaderAlias("address", "住址");
        writer.addHeaderAlias("type", "用户类型");
        writer.addHeaderAlias("status", "用户状态：0 正常（默认） 1已删除 其他数字 其他状态");
        writer.addHeaderAlias("createTime", "创建时间");
        writer.addHeaderAlias("updateTime", "更新时间");
        writer.addHeaderAlias("password", "用户登陆密码");
        writer.addHeaderAlias("deptCode", "部门编码");
        writer.addHeaderAlias("deptName", "部门名称");
        writer.addHeaderAlias("costCenter", "成本中心");
        writer.addHeaderAlias("zjhm", "证件号");
        writer.addHeaderAlias("leibie", "员工类别");
        writer.addHeaderAlias("joinDate", "入职日期");

        // 一次性写出list内的对象到excel，使用默认样式，强制输出标题
        writer.write(list, true);

        // 设置浏览器响应的格式
        response.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet;charset=utf-8");
        String fileName = URLEncoder.encode("MaterialUser信息", "UTF-8");
        response.setHeader("Content-Disposition", "attachment;filename=" + fileName + ".xlsx");

        ServletOutputStream out = response.getOutputStream();
        writer.flush(out, true);
        out.close();
        writer.close();
    }

    @Override
    public List<Map<String, Object>> getUserNameSelect() {
        List<MaterialUserDO> materialUserDOS = this.baseMapper.selectList(Wrappers.<MaterialUserDO>lambdaQuery()
                .orderByAsc(MaterialUserDO::getUserFullName));
        List<Map<String, Object>> outList = new ArrayList<>();
        materialUserDOS.forEach(i->{
            Map<String, Object> map = new HashMap<>();
            map.put("label", i.getUserFullName() );
            map.put("value", i.getId() );
            outList.add(map);
        });
        return outList;
    }


    public LambdaQueryWrapper<MaterialUserDO> getQueryWrapper(MaterialUserSearchDTO searchDTO) {
        return Wrappers.<MaterialUserDO>lambdaQuery()
                .eq(!StrUtil.isBlank(searchDTO.getId()), MaterialUserDO::getId, searchDTO.getId())
                .eq(!StrUtil.isBlank(searchDTO.getUserName()), MaterialUserDO::getUserName, searchDTO.getUserName())
                .eq(searchDTO.getUserId() != null, MaterialUserDO::getUserId, searchDTO.getUserId())
                .eq(!StrUtil.isBlank(searchDTO.getUserFullName()), MaterialUserDO::getUserFullName, searchDTO.getUserFullName())
                .eq(!StrUtil.isBlank(searchDTO.getEmail()), MaterialUserDO::getEmail, searchDTO.getEmail())
                .eq(!StrUtil.isBlank(searchDTO.getPhoneNumber()), MaterialUserDO::getPhoneNumber, searchDTO.getPhoneNumber())
                .eq(!StrUtil.isBlank(searchDTO.getAddress()), MaterialUserDO::getAddress, searchDTO.getAddress())
                .eq(!StrUtil.isBlank(searchDTO.getType()), MaterialUserDO::getType, searchDTO.getType())
                .eq(searchDTO.getStatus() != null, MaterialUserDO::getStatus, searchDTO.getStatus())
                .eq(!StrUtil.isBlank(searchDTO.getPassword()), MaterialUserDO::getPassword, searchDTO.getPassword())
                .eq(!StrUtil.isBlank(searchDTO.getDeptCode()), MaterialUserDO::getDeptCode, searchDTO.getDeptCode())
                .eq(!StrUtil.isBlank(searchDTO.getDeptName()), MaterialUserDO::getDeptName, searchDTO.getDeptName())
                .eq(!StrUtil.isBlank(searchDTO.getCostCenter()), MaterialUserDO::getCostCenter, searchDTO.getCostCenter())
                .eq(!StrUtil.isBlank(searchDTO.getZjhm()), MaterialUserDO::getZjhm, searchDTO.getZjhm())
                .eq(!StrUtil.isBlank(searchDTO.getLeibie()), MaterialUserDO::getLeibie, searchDTO.getLeibie())
                .eq(searchDTO.getJoinDate() != null, MaterialUserDO::getJoinDate, searchDTO.getJoinDate())
                .between(
                        searchDTO.getStartCreateTime() != null && searchDTO.getEndCreateTime() != null,
                        MaterialUserDO::getCreateTime, searchDTO.getStartCreateTime(), searchDTO.getEndCreateTime()
                )
                .orderByDesc(MaterialUserDO::getCreateTime)
                ;
    }


}


