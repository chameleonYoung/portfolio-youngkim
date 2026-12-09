package com.youngkim.portfolio.admin.context.link.service

import com.youngkim.portfolio.admin.data.TableDTO
import com.youngkim.portfolio.domain.entity.Achievement
import com.youngkim.portfolio.domain.entity.Link
import com.youngkim.portfolio.domain.repository.LinkRepository
import org.springframework.stereotype.Service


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
}