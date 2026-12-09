package com.youngkim.portfolio.admin.context.skill.service

import com.youngkim.portfolio.admin.data.TableDTO
import com.youngkim.portfolio.domain.entity.Achievement
import com.youngkim.portfolio.domain.repository.IntroductionRepository
import com.youngkim.portfolio.domain.repository.SkillRepository
import org.springframework.stereotype.Service


@Service
class AdminSkillService(
    private val skillRepository: SkillRepository
)  {
    fun getSkillTable(): TableDTO {
        val classInfo = Achievement::class
        val entities = skillRepository.findAll()

        return TableDTO.from(classInfo, entities)
    }
}