package com.youngkim.portfolio.admin.context.project.controller

import com.youngkim.portfolio.admin.context.project.service.AdminProjectSkillService
import com.youngkim.portfolio.admin.data.FormElementDTO
import com.youngkim.portfolio.admin.data.SelectFormElementDTO
import org.springframework.stereotype.Controller
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping


@Controller
@RequestMapping("/admin/project/skill")
class AdminProjectSkillViewController(
    private val adminProjectSkillService: AdminProjectSkillService
) {
    @GetMapping
    fun projectSkill(model: Model): String {

        val projectLlist = adminProjectSkillService.getProjectList()
        val skillList = adminProjectSkillService.getSkillList()

        val formElements = listOf<FormElementDTO>(
            SelectFormElementDTO("project", 8, projectLlist),
            SelectFormElementDTO("skill",4, skillList)
        )
        model.addAttribute("formElements",formElements)

        val table = adminProjectSkillService.getProjectSkillTable()
        model.addAttribute("table",table)
        model.addAttribute("detailTable",null)


        val pageAttributes = mutableMapOf<String, Any>(
            Pair("menuName","Projects"),
            Pair("pageName",table.name),
            Pair("editable",true),
            Pair("deletable",true),
            Pair("hasDeatils",false)
        )
        model.addAllAttributes(pageAttributes)

        return "admin/page-table";
    }
}