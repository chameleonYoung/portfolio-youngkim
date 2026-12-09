package com.youngkim.portfolio.admin.context.achievement.controller

import com.youngkim.portfolio.admin.context.achievement.service.AdminAchievementService
import com.youngkim.portfolio.admin.data.DateFormElementDTO
import com.youngkim.portfolio.admin.data.FormElementDTO
import com.youngkim.portfolio.admin.data.SelectFormElementDTO
import com.youngkim.portfolio.admin.data.TextFormElementDTO
import org.springframework.stereotype.Controller
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.ui.Model
import org.springframework.web.bind.annotation.GetMapping


@Controller
@RequestMapping("/admin/achievement")
class AdminAchievementViewController(
    private val adminAchievementService: AdminAchievementService
) {

    @GetMapping
    fun achievement(model: Model): String{
        val formElements = listOf<FormElementDTO>(
            TextFormElementDTO("title", 4),
            TextFormElementDTO("description", 8),
            DateFormElementDTO("achievedDate", 5),
            TextFormElementDTO("host", 5),
            SelectFormElementDTO("isActive", 2, listOf(true, toString(), false.toString())),
        )
        model.addAttribute("formElements", formElements)
        val table = adminAchievementService.getAchievementTable()
        model.addAttribute("table",table)
        model.addAttribute("detailTable",null)

        val pageAttributes = mutableMapOf<String, Any>(
            Pair("menuName","Resume"),
            Pair("pageName",table.name),
            Pair("editable",true),
            Pair("deletable",false),
            Pair("hasDeatils",false)
        )
        model.addAllAttributes(pageAttributes)

        return "admin/page-table";
    }
}