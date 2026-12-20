package com.arcrevisor.servette.repository.auth

import com.arcrevisor.servette.model.auth.Device
import com.arcrevisor.servette.model.auth.User
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository
import java.util.UUID

@Repository
interface DeviceRepository : JpaRepository<Device, UUID> {
    fun findByDeviceId(deviceId: UUID): Device?

    fun findAllByUser(user: User): List<Device>
}