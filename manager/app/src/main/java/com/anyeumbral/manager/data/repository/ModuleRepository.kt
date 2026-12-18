package com.anyeumbral.manager.data.repository

import com.anyeumbral.manager.data.model.Module
import com.anyeumbral.manager.data.model.ModuleUpdateInfo

interface ModuleRepository {
    suspend fun getModules(): Result<List<Module>>
    suspend fun checkUpdate(module: Module): Result<ModuleUpdateInfo>
}
