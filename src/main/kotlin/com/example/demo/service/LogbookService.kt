package com.example.demo.service

import com.example.demo.dto.ShiftLogbookDto
import com.example.demo.model.Logbook
import com.example.demo.model.LogbookAsset
import com.example.demo.repository.LogbookRepository
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
class LogbookService(
    private val logbookRepository: LogbookRepository
) {

    @Transactional
    fun saveLogbook(dto: ShiftLogbookDto) {
        val logbook = Logbook(
            date = dto.date,
            shift = dto.shift,
            area = dto.area,
            submitterId = dto.submitterId
        )

        val assets = dto.assets.map { assetDto ->
            LogbookAsset(
                logbook = logbook,
                assetTag = assetDto.assetTag,
                standingAlarms = assetDto.standingAlarms,
                maintenanceStatus = assetDto.maintenanceStatus,
                maintenanceDone = assetDto.maintenanceDone
            )
        }
        
        logbook.assets = assets
        logbookRepository.save(logbook)
    }

    fun getAllLogbooks(): List<Logbook> {
        return logbookRepository.findAll()
    }
}
