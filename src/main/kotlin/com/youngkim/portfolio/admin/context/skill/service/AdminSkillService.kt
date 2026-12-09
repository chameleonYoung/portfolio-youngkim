package com.youngkim.portfolio.admin.context.skill.service

import com.youngkim.portfolio.admin.context.link.form.LinkForm
import com.youngkim.portfolio.admin.context.skill.form.SkillForm
import com.youngkim.portfolio.admin.data.TableDTO
import com.youngkim.portfolio.domain.entity.Achievement
import com.youngkim.portfolio.domain.repository.IntroductionRepository
import com.youngkim.portfolio.domain.repository.SkillRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional


@Service
class AdminSkillService(
    private val skillRepository: SkillRepository
)  {
    fun getSkillTable(): TableDTO {
        val classInfo = Achievement::class
        val entities = skillRepository.findAll()

        return TableDTO.from(classInfo, entities)
    }

    @Transactional
    fun save(form: SkillForm){
        val skill = form.toEntity()
        skillRepository.save(skill)
    }

    @Transactional
    fun update(id: Long, form: SkillForm){
        val skill = form.toEntity(id)
        skillRepository.save(skill)
    }
}