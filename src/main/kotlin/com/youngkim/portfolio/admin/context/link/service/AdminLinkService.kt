package com.youngkim.portfolio.admin.context.link.service

import com.youngkim.portfolio.admin.context.introduction.form.IntroductionForm
import com.youngkim.portfolio.admin.context.link.form.LinkForm
import com.youngkim.portfolio.admin.data.TableDTO
import com.youngkim.portfolio.domain.entity.Achievement
import com.youngkim.portfolio.domain.entity.Link
import com.youngkim.portfolio.domain.repository.LinkRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional


@Service
class AdminLinkService(
    private val linkRepository: LinkRepository
)  {
    fun getLinkTable(): TableDTO {
        val classInfo = Link::class
        val entities = linkRepository.findAll()
2
        return TableDTO.from(classInfo, entities)
    }


    @Transactional
    fun save(form: LinkForm){
        val link = form.toEntity()
        linkRepository.save(link)
    }

    @Transactional
    fun update(id: Long, form: LinkForm){
        val link = form.toEntity(id)
        linkRepository.save(link)
    }
}