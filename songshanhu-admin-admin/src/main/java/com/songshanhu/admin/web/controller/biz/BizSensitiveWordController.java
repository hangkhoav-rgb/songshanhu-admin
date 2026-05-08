package com.songshanhu.admin.web.controller.biz;

import java.util.List;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.songshanhu.admin.biz.sensitive.domain.BizSensitiveWord;
import com.songshanhu.admin.biz.sensitive.service.IBizSensitiveWordService;
import com.songshanhu.admin.common.annotation.Log;
import com.songshanhu.admin.common.core.controller.BaseController;
import com.songshanhu.admin.common.core.domain.AjaxResult;
import com.songshanhu.admin.common.core.page.TableDataInfo;
import com.songshanhu.admin.common.enums.BusinessType;

@Validated
@RestController
@RequestMapping("/biz/sensitive")
public class BizSensitiveWordController extends BaseController
{
    private final IBizSensitiveWordService bizSensitiveWordService;

    public BizSensitiveWordController(IBizSensitiveWordService bizSensitiveWordService)
    {
        this.bizSensitiveWordService = bizSensitiveWordService;
    }

    @PreAuthorize("@ss.hasPermi('biz:sensitive:list')")
    @GetMapping("/list")
    public TableDataInfo list(BizSensitiveWord query)
    {
        startPage();
        List<BizSensitiveWord> list = bizSensitiveWordService.selectBizSensitiveWordList(query);
        return getDataTable(list);
    }

    @PreAuthorize("@ss.hasPermi('biz:sensitive:query')")
    @GetMapping("/{id}")
    public AjaxResult getInfo(@PathVariable Long id)
    {
        return AjaxResult.success(bizSensitiveWordService.selectBizSensitiveWordById(id));
    }

    @Log(title = "敏感词管理", businessType = BusinessType.INSERT)
    @PreAuthorize("@ss.hasPermi('biz:sensitive:add')")
    @PostMapping
    public AjaxResult add(@Validated @RequestBody BizSensitiveWord word)
    {
        return toAjax(bizSensitiveWordService.insertBizSensitiveWord(word));
    }

    @Log(title = "敏感词管理", businessType = BusinessType.UPDATE)
    @PreAuthorize("@ss.hasPermi('biz:sensitive:edit')")
    @PutMapping
    public AjaxResult edit(@Validated @RequestBody BizSensitiveWord word)
    {
        return toAjax(bizSensitiveWordService.updateBizSensitiveWord(word));
    }

    @Log(title = "敏感词管理", businessType = BusinessType.DELETE)
    @PreAuthorize("@ss.hasPermi('biz:sensitive:remove')")
    @DeleteMapping("/{ids}")
    public AjaxResult remove(@PathVariable Long[] ids)
    {
        return toAjax(bizSensitiveWordService.deleteBizSensitiveWordByIds(ids));
    }
}

